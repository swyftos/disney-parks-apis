package com.disney.wdpro.paymentsui.fragments;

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
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Content;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.State;
import com.disney.wdpro.payments.models.SubContent.ValidationItem;
import com.disney.wdpro.payments.models.SubContent.ValidationObj;
import com.disney.wdpro.payments.models.SubContent.ValidationRules;
import com.disney.wdpro.payments.models.SubContent.ValidationSet;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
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
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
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
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\b*\n\u0096\u0001\u0099\u0001¢\u0001¥\u0001¨\u0001\u0018\u00002\u00020\u0001:\u0002®\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0019J1\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u0019J\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\u0019J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b6\u0010-J\u000f\u00107\u001a\u000202H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0002092\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u000209H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000209H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010\u0019J!\u0010F\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010\b2\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010P\u001a\u0004\u0018\u00010\u00112\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ)\u0010]\u001a\u00020\n2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\n¢\u0006\u0004\b_\u0010\u0019R\u0018\u0010`\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010y\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0080\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0089\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0089\u0001R&\u0010\u008e\u0001\u001a\u000f\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u0002090\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010©\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001¨\u0006¯\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/payments/models/Session;", "sessionGiven", "", "displayFormOnly", "<init>", "(Lcom/disney/wdpro/payments/models/Session;Z)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lrm/g;", "b", "applyPaymentCopyStaticTexts", "(Lrm/g;)V", "Landroid/view/View;", "createView", "()Landroid/view/View;", "view", "loadingFomCamera", "viewCreated", "(Landroid/view/View;Z)V", "setIntroHeaders", "()V", "checkMicroBlinkCompat", "launchMicroBlinkActivity", "removeCreditCard", "errorLabel", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionAbstractFloatLabelTextField;", "inputView", "hasFocus", "clearInput", "dismissErrorOnFocus", "(Landroid/view/View;Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionAbstractFloatLabelTextField;ZZ)V", "checkYearAndMonthValidity", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "handleProcessedCards", "(Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "updateCreditCardIcons", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "country", "changeAddressCountry", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)V", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionFloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionFloatLabelTextField;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "updateAddressFields", "(Lcom/disney/wdpro/payments/models/Address;)V", "loadStates", "fullAddress", "()Lcom/disney/wdpro/payments/models/Address;", "", "getStateLabel", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)Ljava/lang/String;", "getStateError", "date", "exprTextWatcher", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "displayCard", "Landroidx/fragment/app/r;", "activity", "loadData", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Landroidx/fragment/app/r;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "showEditMode", "_binding", "Lrm/g;", "cameraVisibility", "I", "enableMicroBlink", "Ljava/lang/Boolean;", "Leg0/b;", "settings", "Leg0/b;", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "mRecognizerBundle", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "mRecognizer", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "onPaymentAddEditCreditNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", PaymentsConstants.EXTRA_SESSION, "Lcom/disney/wdpro/payments/models/Session;", "inLineView", "Z", "dateKeyDel", "removingSlash", "formOnly", "", "analyticsContextMap", "Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteConfirmationAlertDialog", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "activePhoneFormatter", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$nameFilter$1", "nameFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$nameFilter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$cityFilter$1", "cityFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$cityFilter$1;", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "usCanPhoneValidator", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "phoneValidator", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$canadaPostalCodeFormatter$1", "canadaPostalCodeFormatter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$canadaPostalCodeFormatter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$zipCodeFilter$1", "zipCodeFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$zipCodeFilter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$phoneNumberFilter$1", "phoneNumberFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$phoneNumberFilter$1;", "getBinding", "()Lrm/g;", "binding", "OnPaymentAddEditCreditNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditCreditCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditCreditCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n*L\n1#1,1570:1\n1#2:1571\n25#3,11:1572\n*S KotlinDebug\n*F\n+ 1 AddEditCreditCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment\n*L\n1027#1:1572,11\n*E\n"})
public final class AddEditCreditCardFragment extends com.disney.wdpro.commons.f {

    @Nullable
    private rm.g _binding;
    private PhoneNumberFormattingTextWatcher activePhoneFormatter;

    @NotNull
    private Map<String, String> analyticsContextMap;
    private int cameraVisibility;

    @NotNull
    private final AddEditCreditCardFragment$canadaPostalCodeFormatter$1 canadaPostalCodeFormatter;

    @NotNull
    private final AddEditCreditCardFragment$cityFilter$1 cityFilter;
    private boolean dateKeyDel;

    @Nullable
    private DpayAlertDialog deleteConfirmationAlertDialog;

    @Nullable
    private Boolean enableMicroBlink;
    private boolean formOnly;
    private boolean inLineView;
    private BlinkCardRecognizer mRecognizer;
    private RecognizerBundle mRecognizerBundle;

    @NotNull
    private final AddEditCreditCardFragment$nameFilter$1 nameFilter;
    private OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener;

    @Nullable
    private PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;

    @NotNull
    private final AddEditCreditCardFragment$phoneNumberFilter$1 phoneNumberFilter;

    @NotNull
    private final PhoneValidator phoneValidator;
    private boolean removingSlash;

    @Nullable
    private Session session;
    private eg0.b settings;

    @NotNull
    private final UsCanadaPhoneValidator usCanPhoneValidator;
    private CreditCardEntryViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @NotNull
    private final AddEditCreditCardFragment$zipCodeFilter$1 zipCodeFilter;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH&J\u001a\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J$\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H&J,\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\bH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001c\u001a\u00020\u0003H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "", "onSaveCreditCard", "", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onReadyToProcess", "ready", "", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onSessionLoaded", "loaded", "error", "", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "onCardsProcessed", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsRemoved", "removed", "navigateBack", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentAddEditCreditNavigationListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void onSaveCreditCard$default(OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSaveCreditCard");
            }
            if ((i & 1) != 0) {
                displayCard = null;
            }
            onPaymentAddEditCreditNavigationListener.onSaveCreditCard(displayCard);
        }

        void navigateBack();

        void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry);

        void onCardsRemoved(@NotNull DisplayCard removed);

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards);

        void onSaveCreditCard(@Nullable DisplayCard displayCard);

        void onSessionLoaded(boolean loaded, @Nullable Throwable error);

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AddEditCreditCardFragment() {
        Session session = null;
        this(session, false, 3, session);
    }

    private final void addCreditCard(DisplayCard card) {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.onSaveCreditCard(card);
    }

    private final void applyPaymentCopyStaticTexts(rm.g b) {
        b.cardMergeErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_merge_error"));
        b.requiredHint.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_required_hint"));
        b.creditCardNumberErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_card_num_error"));
        b.expDateErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_error"));
        b.creditSecurityCodeErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_sec_error"));
        b.cardHolderNameErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error"));
        b.creditAddressSectionLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_billing_address"));
        b.creditCountryErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_country"));
        b.creditAddressLineOneErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_one_error"));
        b.creditAddressLineTwoErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_error"));
        b.creditCityErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_error"));
        b.creditStateErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state_error"));
        b.creditPostalCodeErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_error"));
        b.creditPhoneNumberErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_phone_num_error"));
        b.creditSaveCardToProfile.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile"));
        b.creditSaveCardToProfileHint.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info"));
        b.walletLimitPrompt.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_limit_error"));
        b.creditSavePaymentCard.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_continue_button"));
        b.removeCardButton.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_card_label"));
        b.walletDeletePrompt.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_item_wallet_card_removable_warning_message"));
        b.creditCardNumberField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_num_label"));
        b.expDateField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_label"));
        b.creditSecurityCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_label"));
        b.cardHolderNameField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_label"));
        b.creditCountryPickerField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_country_label"));
        b.creditAddressLineOneField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_one_label"));
        b.creditAddressLineTwoField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_two_label"));
        b.creditCityField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_label"));
        b.creditStateField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_territory"));
        b.creditStatePickerField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state_label"));
        b.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_label"));
        b.creditPhoneNumberField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_phone_num_label"));
        b.disVisaCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_disney_visa_card"));
        b.visaCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_visa_card"));
        b.masCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_master_card"));
        b.discoverCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_discover_card"));
        b.amxCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_amex_card"));
        b.dinersCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_diners_club_card"));
        b.jpCtyBnkCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_jcb_card"));
        b.chnaUnPyCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_china_union_pay"));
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
    private final void changeAddressCountry(Country country) {
        rm.g gVar = get_binding();
        if (gVar != null) {
            CardValidator.INSTANCE.setCountry(country);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditAddressLineOneField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditAddressLineOneField");
            clearFloatingLabel(dpayHyperionContentAwareTextField);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.creditAddressLineTwoField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "creditAddressLineTwoField");
            clearFloatingLabel(dpayHyperionContentAwareTextField2);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.creditCityField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField3, "creditCityField");
            clearFloatingLabel(dpayHyperionContentAwareTextField3);
            gVar.creditCityErrorLabel.setVisibility(4);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.creditStateField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField4, "creditStateField");
            clearFloatingLabel(dpayHyperionContentAwareTextField4);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5 = gVar.creditPostalCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField5, "creditPostalCodeField");
            clearFloatingLabel(dpayHyperionContentAwareTextField5);
            gVar.creditStatePickerField.setEmptyAllowed(true);
            gVar.creditStatePickerField.clearWithoutAnnouncingAccessibilityError();
            gVar.creditStatePickerField.setEmptyAllowed(false);
            gVar.creditPostalCodeField.getEditText().removeTextChangedListener(this.canadaPostalCodeFormatter);
            gVar.creditPostalCodeField.clearFilters();
            String iso2 = country.getIso2();
            if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
                gVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_label"));
                gVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(5));
                gVar.creditPostalCodeField.getEditText().setInputType(2);
                gVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_empty_error"));
            } else if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
                gVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label"));
                gVar.creditPostalCodeField.getEditText().setInputType(1);
                gVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(8));
                gVar.creditPostalCodeField.addFilter(new InputFilter.AllCaps());
                gVar.creditPostalCodeField.addFilter((InputFilter) this.zipCodeFilter);
                gVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_empty_error"));
                gVar.creditPostalCodeField.getEditText().addTextChangedListener(this.canadaPostalCodeFormatter);
            } else if (Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
                gVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label"));
                gVar.creditPostalCodeField.getEditText().setInputType(1);
                gVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(8));
                gVar.creditPostalCodeField.addFilter(new InputFilter.AllCaps());
                gVar.creditPostalCodeField.addFilter((InputFilter) this.zipCodeFilter);
                gVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_empty_error"));
            } else {
                gVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label"));
                gVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(10));
                gVar.creditPostalCodeField.addFilter((InputFilter) this.zipCodeFilter);
                gVar.creditPostalCodeField.getEditText().setInputType(1);
                gVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_empty_error"));
            }
            loadStates(country);
        }
    }

    private final void checkMicroBlinkCompat() {
        Boolean boolValueOf;
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel != null) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            boolValueOf = Boolean.valueOf(cardValidator.checkMicroBlinkCompat(contextRequireContext, paymentViewModel));
        } else {
            boolValueOf = null;
        }
        this.enableMicroBlink = boolValueOf;
        this.cameraVisibility = Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 0 : 8;
    }

    private final void checkYearAndMonthValidity() {
        rm.g gVar = get_binding();
        if (gVar != null) {
            if (gVar.expDateField.isValid()) {
                CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel = null;
                }
                if (!creditCardEntryViewModel.checkExpirationDate()) {
                    gVar.expDateErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_error"));
                    gVar.expDateField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_date_error"));
                    gVar.expDateField.showNotValid(true);
                    return;
                }
            }
            if (gVar.expDateField.validate()) {
                String text = gVar.expDateField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (StringsKt.isBlank(text)) {
                    return;
                }
                gVar.expDateField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_four_digit_year_error"));
                gVar.expDateErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_four_digit_year_error"));
                gVar.expDateField.displayValidationStatus();
                gVar.expDateErrorLabel.setVisibility(4);
            }
        }
    }

    private final void clearFloatingLabel(DpayHyperionFloatLabelTextField input) {
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
        input.hideLabel();
    }

    /* JADX WARN: Code duplicated, block: B:122:0x041d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107  */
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
    private final View createView() {
        final String strPaymentCopy;
        final String strReplace$default;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem state;
        String strValueOf;
        ValidationObj billingInfo;
        ValidationSet validations2;
        ValidationItem cardholderName;
        String strValueOf2;
        String walletLogo;
        ImageView imageView;
        final rm.g gVar = get_binding();
        if (gVar != null) {
            applyPaymentCopyStaticTexts(gVar);
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (this.inLineView) {
                CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
                if (creditCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel2 = null;
                }
                creditCardEntryViewModel2.getCardToSave().observe(getViewLifecycleOwner(), new AddEditCreditCardFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.i0
                    public final Object invoke(Object obj) {
                        return AddEditCreditCardFragment.createView$lambda$0$0(this.a, gVar, (DisplayCard) obj);
                    }
                }));
            }
            CardValidator cardValidator = CardValidator.INSTANCE;
            cardValidator.setYearLength(4);
            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
            if (contentCopyData != null && (walletLogo = ContentCopyHelperKt.getWalletLogo(contentCopyData)) != null && cardValidator.getFinancialSettingsHelper().getShowWallet() && (imageView = gVar.walletLogo) != null) {
                ImageDownloaderUtilKt.getIcon(imageView, walletLogo);
            }
            gVar.creditSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.u0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditCreditCardFragment.createView$lambda$0$2(this.a, view);
                }
            });
            if (this.formOnly) {
                gVar.creditSavePaymentCard.setVisibility(8);
                PaymentViewModel paymentViewModel = this.payViewModel;
                if (paymentViewModel != null) {
                    paymentViewModel.removeCreditCards();
                }
            }
            List<com.disney.wdpro.support.input.validation.e> validators = gVar.creditCardNumberField.getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            validators.add(creditCardEntryViewModel3.getCreditCardValidator());
            gVar.creditCardNumberField.addFilter(new InputFilter.LengthFilter(19));
            gVar.creditCardNumberField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.x0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$3(gVar);
                }
            });
            gVar.cardHolderNameField.addFilter((InputFilter) this.nameFilter);
            gVar.cardHolderNameField.addFilter(new InputFilter.LengthFilter(100));
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.cardHolderNameField;
            final String errorFromCopy = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.MIN_LENGTH);
            if (errorFromCopy == null) {
                errorFromCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$5
                public boolean validate(String input) {
                    gVar.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    return CardValidator.INSTANCE.validateCardHolderNameMinLength(input);
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.cardHolderNameField;
            String errorFromCopy2 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.MAX_LENGTH_DYNAMIC);
            if (errorFromCopy2 == null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            } else {
                ValidationRules validatorRules = cardValidator.getValidatorRules();
                strPaymentCopy = StringsKt.replace$default(errorFromCopy2, PaymentsConstants.ARG_TWO_REPLACE, (validatorRules == null || (billingInfo = validatorRules.getBillingInfo()) == null || (validations2 = billingInfo.getValidations()) == null || (cardholderName = validations2.getCardholderName()) == null || (strValueOf2 = String.valueOf(cardholderName.getMaxLen())) == null) ? "" : strValueOf2, false, 4, (Object) null);
                if (strPaymentCopy == null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
                }
            }
            dpayHyperionContentAwareTextField2.addValidator(new com.disney.wdpro.support.input.validation.a(strPaymentCopy) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$6
                public boolean validate(String input) {
                    gVar.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    return CardValidator.INSTANCE.validateCardHolderNameMaxLength(input);
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.cardHolderNameField;
            final String errorFromCopy3 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.PATTERN);
            if (errorFromCopy3 == null) {
                errorFromCopy3 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField3.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy3) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$7
                public boolean validate(String input) {
                    gVar.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    return CardValidator.INSTANCE.validateCardHolderNameCharacters(input);
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.cardHolderNameField;
            final String errorFromCopy4 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_NAME, PaymentsConstants.REQUIRED);
            if (errorFromCopy4 == null) {
                errorFromCopy4 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField4.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy4) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$8
                public boolean validate(String input) {
                    String strReplace$default2;
                    gVar.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    return (input == null || (strReplace$default2 = StringsKt.replace$default(input, " ", "", false, 4, (Object) null)) == null || strReplace$default2.length() <= 0) ? false : true;
                }
            });
            gVar.cardHolderNameField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.y0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$4(gVar);
                }
            });
            gVar.creditSecurityCodeField.getEditText().setTypeface(Typeface.DEFAULT);
            gVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
            gVar.creditSecurityCodeField.getEditText().setInputType(2);
            gVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
            List<com.disney.wdpro.support.input.validation.e> validators2 = gVar.creditSecurityCodeField.getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel4 = null;
            }
            validators2.add(creditCardEntryViewModel4.getSecurityCodeValidator());
            gVar.creditSecurityCodeField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.z0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$5(gVar);
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators3 = gVar.creditStateField.getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel5 = this.viewModel;
            if (creditCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel5 = null;
            }
            validators3.add(creditCardEntryViewModel5.getStateValidator());
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5 = gVar.creditStateField;
            String errorFromCopy5 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_STATE, PaymentsConstants.MAX_LENGTH_DYNAMIC);
            if (errorFromCopy5 != null) {
                ValidationRules validatorRules2 = cardValidator.getValidatorRules();
                strReplace$default = StringsKt.replace$default(errorFromCopy5, PaymentsConstants.ARG_TWO_REPLACE, (validatorRules2 == null || (address = validatorRules2.getAddress()) == null || (validations = address.getValidations()) == null || (state = validations.getState()) == null || (strValueOf = String.valueOf(state.getMaxLen())) == null) ? "" : strValueOf, false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            dpayHyperionContentAwareTextField5.addValidator(new com.disney.wdpro.support.input.validation.a(strReplace$default) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$11
                public boolean validate(String input) {
                    ValidationObj address2;
                    ValidationSet validations3;
                    ValidationItem state2;
                    ValidationObj address3;
                    ValidationSet validations4;
                    ValidationItem state3;
                    gVar.creditStateErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    if (input == null) {
                        return false;
                    }
                    CardValidator cardValidator2 = CardValidator.INSTANCE;
                    ValidationRules validatorRules3 = cardValidator2.getValidatorRules();
                    int minLen = (validatorRules3 == null || (address3 = validatorRules3.getAddress()) == null || (validations4 = address3.getValidations()) == null || (state3 = validations4.getState()) == null) ? 0 : state3.getMinLen();
                    ValidationRules validatorRules4 = cardValidator2.getValidatorRules();
                    int maxLen = (validatorRules4 == null || (address2 = validatorRules4.getAddress()) == null || (validations3 = address2.getValidations()) == null || (state2 = validations3.getState()) == null) ? 28 : state2.getMaxLen();
                    int length = input.length();
                    return minLen <= length && length <= maxLen;
                }
            });
            Context activity = getActivity();
            if (activity != null) {
                CreditCardEntryViewModel creditCardEntryViewModel6 = this.viewModel;
                if (creditCardEntryViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel6 = null;
                }
                Country[] countryList = creditCardEntryViewModel6.getCountryList();
                if (countryList != null) {
                    DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditCountryPickerField;
                    Intrinsics.checkNotNull(dpayHyperionPickerTextField, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField<com.disney.wdpro.payments.models.SubContent.Country>");
                    dpayHyperionPickerTextField.loadContent(countryList, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_country"), activity);
                }
                CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
                if (creditCardEntryViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel7 = null;
                }
                List<com.disney.wdpro.support.international_phone_numbers.e> countryCodeList = creditCardEntryViewModel7.getCountryCodeList();
                if (countryCodeList != null) {
                    DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = gVar.creditCountryCodePicker;
                    Intrinsics.checkNotNull(dpayHyperionInternationalPhoneNumberPicker, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker");
                    dpayHyperionInternationalPhoneNumberPicker.loadContent(countryCodeList, PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_country_code"));
                }
            }
            gVar.creditCountryPickerField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.a1
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$7(gVar);
                }
            });
            if (!cardValidator.getFinancialSettingsHelper().getPhoneNumberRequired()) {
                gVar.creditContainerHomePhoneNumber.setVisibility(8);
            }
            gVar.creditPhoneNumberField.getEditText().setInputType(3);
            gVar.creditPhoneNumberField.addFilter((InputFilter) this.phoneNumberFilter);
            CreditCardEntryViewModel creditCardEntryViewModel8 = this.viewModel;
            if (creditCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel8 = null;
            }
            this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(creditCardEntryViewModel8.getPhoneCountry());
            EditText editText = gVar.creditPhoneNumberField.getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = this.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher = null;
            }
            editText.addTextChangedListener(phoneNumberFormattingTextWatcher);
            gVar.creditPhoneNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.c1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddEditCreditCardFragment.createView$lambda$0$8(gVar, this, view, z);
                }
            });
            gVar.expDateField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField6 = gVar.expDateField;
            final String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_exp_month_error");
            dpayHyperionContentAwareTextField6.addValidator(new com.disney.wdpro.support.input.validation.a(strPaymentCopy2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$15
                public boolean validate(String input) {
                    gVar.expDateErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    return CardValidator.INSTANCE.validateMonth(input);
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField7 = gVar.expDateField;
            final String strPaymentCopy3 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_four_digit_year_error");
            dpayHyperionContentAwareTextField7.addValidator(new com.disney.wdpro.support.input.validation.a(strPaymentCopy3) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$16
                public boolean validate(String input) {
                    gVar.expDateErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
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
            gVar.creditAddressLineOneField.addFilter(new InputFilter.LengthFilter(30));
            gVar.creditAddressLineTwoField.addFilter(new InputFilter.LengthFilter(30));
            gVar.creditAddressLineOneField.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.fragments.d1
                public final boolean validate(String str) {
                    return AddEditCreditCardFragment.createView$lambda$0$9(str);
                }
            });
            gVar.creditAddressLineTwoField.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.fragments.e1
                public final boolean validate(String str) {
                    return AddEditCreditCardFragment.createView$lambda$0$10(str);
                }
            });
            gVar.creditAddressLineOneField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.f1
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$11(gVar);
                }
            });
            gVar.creditAddressLineTwoField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.j0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$12(gVar);
                }
            });
            gVar.creditCityField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.k0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$13(gVar);
                }
            });
            gVar.creditStateField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.l0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$14(gVar);
                }
            });
            gVar.creditStatePickerField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.m0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$15(gVar);
                }
            });
            gVar.creditPhoneNumberField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.n0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$16(gVar);
                }
            });
            gVar.creditPostalCodeField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.o0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$17(gVar);
                }
            });
            gVar.expDateField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.p0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
                public final void onValidationErrorFired() {
                    AddEditCreditCardFragment.createView$lambda$0$18(gVar);
                }
            });
            gVar.creditCityField.addFilter(new InputFilter.LengthFilter(28));
            gVar.creditCityField.addFilter((InputFilter) this.cityFilter);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField8 = gVar.creditCityField;
            final String errorFromCopy6 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_CITY, PaymentsConstants.MIN_LENGTH);
            if (errorFromCopy6 == null) {
                errorFromCopy6 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_length_error");
            }
            dpayHyperionContentAwareTextField8.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy6) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$27
                public boolean validate(String input) {
                    ValidationObj address2;
                    ValidationSet validations3;
                    ValidationItem city;
                    ValidationObj address3;
                    ValidationSet validations4;
                    ValidationItem city2;
                    gVar.creditCityErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    if (input == null) {
                        return false;
                    }
                    CardValidator cardValidator2 = CardValidator.INSTANCE;
                    ValidationRules validatorRules3 = cardValidator2.getValidatorRules();
                    int minLen = (validatorRules3 == null || (address3 = validatorRules3.getAddress()) == null || (validations4 = address3.getValidations()) == null || (city2 = validations4.getCity()) == null) ? 2 : city2.getMinLen();
                    ValidationRules validatorRules4 = cardValidator2.getValidatorRules();
                    int maxLen = (validatorRules4 == null || (address2 = validatorRules4.getAddress()) == null || (validations3 = address2.getValidations()) == null || (city = validations3.getCity()) == null) ? 28 : city.getMaxLen();
                    int length = input.length();
                    return minLen <= length && length <= maxLen;
                }
            });
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField9 = gVar.creditCityField;
            final String errorFromCopy7 = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_CITY, PaymentsConstants.REQUIRED);
            if (errorFromCopy7 == null) {
                errorFromCopy7 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_error");
            }
            dpayHyperionContentAwareTextField9.addValidator(new com.disney.wdpro.support.input.validation.a(errorFromCopy7) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$createView$1$28
                public boolean validate(String input) {
                    gVar.creditCityErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    if (input != null) {
                        return CardValidator.INSTANCE.validateCity(input);
                    }
                    return false;
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators4 = gVar.creditPostalCodeField.getValidators();
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.viewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel9 = null;
            }
            validators4.add(creditCardEntryViewModel9.getPostalCodeValidator());
            gVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(10));
            gVar.creditCountryPickerField.setClearButtonEnable(false);
            UsCanadaPhoneValidator usCanadaPhoneValidator = this.usCanPhoneValidator;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            usCanadaPhoneValidator.setErrorMessage(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_phone_num_error_us_can"));
            PhoneValidator phoneValidator = this.phoneValidator;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            phoneValidator.setErrorMessage(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_phone_num_error"));
            CreditCardEntryViewModel creditCardEntryViewModel10 = this.viewModel;
            if (creditCardEntryViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel10 = null;
            }
            if (Intrinsics.areEqual(creditCardEntryViewModel10.getPhoneCountry(), Locale.US.getCountry())) {
                gVar.creditPhoneNumberField.getValidators().add(this.usCanPhoneValidator);
                gVar.creditPhoneNumberField.setErrorMessage(this.usCanPhoneValidator.getErrorMessage());
            } else {
                CreditCardEntryViewModel creditCardEntryViewModel11 = this.viewModel;
                if (creditCardEntryViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel11 = null;
                }
                if (Intrinsics.areEqual(creditCardEntryViewModel11.getPhoneCountry(), Locale.CANADA.getCountry())) {
                    gVar.creditPhoneNumberField.getValidators().add(this.usCanPhoneValidator);
                    gVar.creditPhoneNumberField.setErrorMessage(this.usCanPhoneValidator.getErrorMessage());
                } else {
                    gVar.creditPhoneNumberField.getValidators().add(this.phoneValidator);
                    gVar.creditPhoneNumberField.setErrorMessage(this.phoneValidator.getErrorMessage());
                }
            }
            CreditCardEntryViewModel creditCardEntryViewModel12 = this.viewModel;
            if (creditCardEntryViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel12 = null;
            }
            creditCardEntryViewModel12.getTokenizeError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.r0
                public final void onChanged(Object obj) {
                    AddEditCreditCardFragment.createView$lambda$0$19(gVar, this, (Throwable) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel13 = this.viewModel;
            if (creditCardEntryViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel13 = null;
            }
            creditCardEntryViewModel13.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.s0
                public final void onChanged(Object obj) {
                    AddEditCreditCardFragment.createView$lambda$0$20(gVar, this, (String) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel14 = this.viewModel;
            if (creditCardEntryViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel14 = null;
            }
            creditCardEntryViewModel14.getIssuer().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.t0
                public final void onChanged(Object obj) {
                    AddEditCreditCardFragment.createView$lambda$0$21(gVar, this, (IssuerNameEnum) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel15 = this.viewModel;
            if (creditCardEntryViewModel15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel15;
            }
            creditCardEntryViewModel.getReadyToAdd().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.v0
                public final void onChanged(Object obj) {
                    AddEditCreditCardFragment.createView$lambda$0$22(this.a, gVar, (Boolean) obj);
                }
            });
            LinearLayout linearLayout = gVar.scanCardImage;
            checkMicroBlinkCompat();
            linearLayout.setVisibility(this.cameraVisibility);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditCreditCardFragment.createView$lambda$0$23$0(this.a, view);
                }
            });
        }
        return getView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createView$lambda$0$0(final AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, DisplayCard displayCard) {
        if (displayCard != null) {
            final PaymentViewModel paymentViewModel = addEditCreditCardFragment.payViewModel;
            if (paymentViewModel != null) {
                paymentViewModel.removeCreditCards();
                CardHelperKt.applyFlagsForProcessing(displayCard);
                paymentViewModel.getReadyStatus().observe(addEditCreditCardFragment.getViewLifecycleOwner(), new AddEditCreditCardFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.j
                    public final Object invoke(Object obj) {
                        return AddEditCreditCardFragment.createView$lambda$0$0$0$0$0(this.a, paymentViewModel, (Boolean) obj);
                    }
                }));
                PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
            } else {
                addEditCreditCardFragment.addCreditCard(displayCard);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createView$lambda$0$0$0$0$0(AddEditCreditCardFragment addEditCreditCardFragment, PaymentViewModel paymentViewModel, Boolean bool) {
        if (bool != null) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCardFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            onPaymentAddEditCreditNavigationListener.onReadyToProcess(bool.booleanValue(), paymentViewModel.basicCardDetails());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createView$lambda$0$10(String str) {
        return CardValidator.INSTANCE.validateOtherAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$11(rm.g gVar) {
        gVar.creditAddressLineOneErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$12(rm.g gVar) {
        gVar.creditAddressLineTwoErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$13(rm.g gVar) {
        gVar.creditCityErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$14(rm.g gVar) {
        gVar.creditStateErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$15(rm.g gVar) {
        gVar.creditStateErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$16(rm.g gVar) {
        gVar.creditPhoneNumberErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$17(rm.g gVar) {
        gVar.creditPostalCodeErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$18(rm.g gVar) {
        gVar.expDateErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$19(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, Throwable th) {
        if (th != null) {
            gVar.scanCardImage.setVisibility(addEditCreditCardFragment.cameraVisibility);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) addEditCreditCardFragment).crashHelper.recordCustomEvent("Failed to Tokenize CC", "Tokenize failure", linkedHashMap);
            gVar.creditCardNumberField.showNotValid(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$2(AddEditCreditCardFragment addEditCreditCardFragment, View view) {
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.saveCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$20(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        PaymentViewModel paymentViewModel;
        String strPaymentCopy;
        if (str != null) {
            gVar.creditCardNumberField.setText(str);
            gVar.creditCardNumberField.getEditText().setSelection(str.length());
            CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
            CreditCardEntryViewModel creditCardEntryViewModel2 = null;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            if (!creditCardEntryViewModel.getEditMode() && (paymentViewModel = addEditCreditCardFragment.payViewModel) != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCardFragment.viewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel3 = null;
                }
                if (ErrorExentionsKt.isCardInWalletOrOrder(paymentViewModel, creditCardEntryViewModel3)) {
                    CreditCardEntryViewModel creditCardEntryViewModel4 = addEditCreditCardFragment.viewModel;
                    if (creditCardEntryViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        creditCardEntryViewModel2 = creditCardEntryViewModel4;
                    }
                    creditCardEntryViewModel2.setDuplicate(true);
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditCardNumberField;
                    TextView textView = gVar.creditCardNumberErrorLabel;
                    ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
                    if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getDuplicateCardLabel(contentCopyData)) == null) {
                        Context contextRequireContext = addEditCreditCardFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        strPaymentCopy = PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_duplicate_error");
                    }
                    textView.setText(strPaymentCopy);
                    dpayHyperionContentAwareTextField.showNotValid(true);
                    return;
                }
            }
            CreditCardEntryViewModel creditCardEntryViewModel5 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel5 = null;
            }
            creditCardEntryViewModel5.setDuplicate(false);
            gVar.creditCardNumberField.setHelperText(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$21(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, IssuerNameEnum issuerNameEnum) {
        if (issuerNameEnum == null) {
            gVar.scanCardImage.setVisibility(addEditCreditCardFragment.cameraVisibility);
            return;
        }
        gVar.scanCardImage.setVisibility(8);
        gVar.creditSecurityCodeField.getEditText().setFilters(issuerNameEnum == IssuerNameEnum.AMX ? new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)} : new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        addEditCreditCardFragment.updateAddressFields(addEditCreditCardFragment.fullAddress());
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$22(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!addEditCreditCardFragment.formOnly) {
                gVar.creditSavePaymentCard.setEnabled(zBooleanValue);
                return;
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (zBooleanValue) {
                CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCardFragment.viewModel;
                if (creditCardEntryViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    creditCardEntryViewModel = creditCardEntryViewModel2;
                }
                creditCardEntryViewModel.saveCard();
                return;
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = addEditCreditCardFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.onReadyToProcess(false, CollectionsKt.emptyList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$23$0(AddEditCreditCardFragment addEditCreditCardFragment, View view) {
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCardFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.AddCard_Scan, MapsKt.emptyMap());
        if (addEditCreditCardFragment.enableMicroBlink == null) {
            addEditCreditCardFragment.checkMicroBlinkCompat();
        }
        if (Intrinsics.areEqual(addEditCreditCardFragment.enableMicroBlink, Boolean.TRUE)) {
            LogInstrumentation.d("MicroBlink", "BlinkCard is supported!");
            addEditCreditCardFragment.launchMicroBlinkActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$3(rm.g gVar) {
        gVar.creditCardNumberErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$4(rm.g gVar) {
        gVar.cardHolderNameErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$5(rm.g gVar) {
        gVar.creditSecurityCodeErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0$7(rm.g gVar) {
        gVar.creditCountryErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    public static final void createView$lambda$0$8(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, View view, boolean z) {
        Editable text;
        if (z || (text = gVar.creditPhoneNumberField.getEditText().getText()) == null || text.length() == 0) {
            return;
        }
        String strReplace = new Regex("[^\\d]").replace(text, "");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        if (Intrinsics.areEqual(creditCardEntryViewModel.getPhoneCountry(), Locale.US.getCountry())) {
            strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            if (Intrinsics.areEqual(creditCardEntryViewModel2.getPhoneCountry(), Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
        }
        gVar.creditPhoneNumberField.getEditText().setText(strReplace);
        EditText editText = gVar.creditPhoneNumberField.getEditText();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher2 = addEditCreditCardFragment.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            phoneNumberFormattingTextWatcher2 = null;
        }
        editText.removeTextChangedListener(phoneNumberFormattingTextWatcher2);
        CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel3 = null;
        }
        addEditCreditCardFragment.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(creditCardEntryViewModel3.getPhoneCountry());
        EditText editText2 = gVar.creditPhoneNumberField.getEditText();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher3 = addEditCreditCardFragment.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            phoneNumberFormattingTextWatcher3 = null;
        }
        editText2.addTextChangedListener(phoneNumberFormattingTextWatcher3);
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher4 = addEditCreditCardFragment.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
        } else {
            phoneNumberFormattingTextWatcher = phoneNumberFormattingTextWatcher4;
        }
        phoneNumberFormattingTextWatcher.afterTextChanged(gVar.creditPhoneNumberField.getEditText().getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createView$lambda$0$9(String str) {
        return CardValidator.INSTANCE.validateAddressLine(str);
    }

    private final void dismissErrorOnFocus(View errorLabel, DpayHyperionAbstractFloatLabelTextField inputView, boolean hasFocus, boolean clearInput) {
        if (!hasFocus) {
            inputView.displayValidationStatus();
            return;
        }
        errorLabel.setVisibility(4);
        inputView.updateBackground();
        if (clearInput) {
            inputView.clearWithoutAnnouncingAccessibilityError();
        }
    }

    static /* synthetic */ void dismissErrorOnFocus$default(AddEditCreditCardFragment addEditCreditCardFragment, View view, DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        addEditCreditCardFragment.dismissErrorOnFocus(view, dpayHyperionAbstractFloatLabelTextField, z, z2);
    }

    private final void exprTextWatcher(String date) {
        rm.g gVar = get_binding();
        if (gVar != null) {
            if (this.dateKeyDel || this.removingSlash) {
                if (this.removingSlash) {
                    return;
                }
                if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null)) {
                    String strSubstring = date.substring(0, date.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    gVar.expDateField.getEditText().setText(strSubstring);
                    try {
                        gVar.expDateField.getEditText().setSelection(strSubstring.length());
                    } catch (IndexOutOfBoundsException unused) {
                        gVar.expDateField.getEditText().setSelection(gVar.expDateField.getEditText().getText().length());
                    }
                }
                this.removingSlash = true;
                this.dateKeyDel = false;
                return;
            }
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 2) {
                String str = date + "/";
                gVar.expDateField.getEditText().setText(str);
                gVar.expDateField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null) || date.length() != 3 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                if (date.length() != 6 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                    return;
                }
                String strAddSlashToDate = CardValidator.INSTANCE.addSlashToDate(date);
                gVar.expDateField.getEditText().setText(strAddSlashToDate);
                gVar.expDateField.getEditText().setSelection(strAddSlashToDate.length());
                return;
            }
            String strSubstring2 = date.substring(0, date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = date.substring(date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + "/" + strSubstring3;
            gVar.expDateField.getEditText().setText(str2);
            gVar.expDateField.getEditText().setSelection(str2.length());
        }
    }

    private final Address fullAddress() {
        String code;
        DpayHyperionPickerTextField dpayHyperionPickerTextField;
        DpayHyperionPickerTextField dpayHyperionPickerTextField2;
        String iso2;
        DpayHyperionPickerTextField dpayHyperionPickerTextField3;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        DpayHyperionPickerTextField dpayHyperionPickerTextField4;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField6;
        rm.g gVar = get_binding();
        String text = null;
        String strValueOf = String.valueOf((gVar == null || (dpayHyperionContentAwareTextField6 = gVar.creditPostalCodeField) == null) ? null : dpayHyperionContentAwareTextField6.getText());
        rm.g gVar2 = get_binding();
        if (gVar2 == null || (dpayHyperionContentAwareTextField4 = gVar2.creditStateField) == null || dpayHyperionContentAwareTextField4.getVisibility() != 0) {
            rm.g gVar3 = get_binding();
            if (((gVar3 == null || (dpayHyperionPickerTextField2 = gVar3.creditStatePickerField) == null) ? null : dpayHyperionPickerTextField2.getSelectedEntry()) == null) {
                code = null;
            } else {
                rm.g gVar4 = get_binding();
                Object selectedEntry = (gVar4 == null || (dpayHyperionPickerTextField = gVar4.creditStatePickerField) == null) ? null : dpayHyperionPickerTextField.getSelectedEntry();
                Intrinsics.checkNotNull(selectedEntry, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.State");
                code = ((State) selectedEntry).getCode();
            }
        } else {
            rm.g gVar5 = get_binding();
            code = String.valueOf((gVar5 == null || (dpayHyperionContentAwareTextField5 = gVar5.creditStateField) == null) ? null : dpayHyperionContentAwareTextField5.getText());
        }
        rm.g gVar6 = get_binding();
        String strValueOf2 = String.valueOf((gVar6 == null || (dpayHyperionContentAwareTextField3 = gVar6.creditAddressLineOneField) == null) ? null : dpayHyperionContentAwareTextField3.getText());
        rm.g gVar7 = get_binding();
        String strValueOf3 = String.valueOf((gVar7 == null || (dpayHyperionContentAwareTextField2 = gVar7.creditAddressLineTwoField) == null) ? null : dpayHyperionContentAwareTextField2.getText());
        rm.g gVar8 = get_binding();
        if (((gVar8 == null || (dpayHyperionPickerTextField4 = gVar8.creditCountryPickerField) == null) ? null : dpayHyperionPickerTextField4.getSelectedEntry()) == null) {
            iso2 = null;
        } else {
            rm.g gVar9 = get_binding();
            Object selectedEntry2 = (gVar9 == null || (dpayHyperionPickerTextField3 = gVar9.creditCountryPickerField) == null) ? null : dpayHyperionPickerTextField3.getSelectedEntry();
            Intrinsics.checkNotNull(selectedEntry2, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            iso2 = ((Country) selectedEntry2).getIso2();
        }
        rm.g gVar10 = get_binding();
        if (gVar10 != null && (dpayHyperionContentAwareTextField = gVar10.creditCityField) != null) {
            text = dpayHyperionContentAwareTextField.getText();
        }
        return new Address(strValueOf, code, strValueOf2, strValueOf3, iso2, String.valueOf(text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final rm.g get_binding() {
        return this._binding;
    }

    private final String getStateError(Country country) {
        Map<String, ?> globalErrors;
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state_error");
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_province_error");
        }
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        Object obj = (contentCopyData == null || (globalErrors = contentCopyData.getGlobalErrors()) == null) ? null : globalErrors.get("generic");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_error") : str;
    }

    private final String getStateLabel(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state");
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_province");
        }
        return Intrinsics.areEqual(iso2, Locale.UK.getCountry()) ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_county") : PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_territory");
    }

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
    private final void handleProcessedCards(ProcessedCards processedCards) {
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
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, 1) : false;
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
            Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
            String str = PaymentsAnalyticsEventKt.E500;
            if (declined2 == null) {
                if (processedCards.getFailed() != null) {
                    Map<String, BaseCardDetails> failed2 = processedCards.getFailed();
                    Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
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
                if (paymentErrorCode != null) {
                    str = paymentErrorCode;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map2, onPaymentAddEditCreditNavigationListener, message, size, str);
                onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener2;
                }
                onPaymentAddEditCreditNavigationListener3.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                return;
            }
            Map<String, BaseCardDetails> declined3 = processedCards.getDeclined();
            Intrinsics.checkNotNullExpressionValue(declined3, "getDeclined(...)");
            if (declined3.isEmpty()) {
                if (processedCards.getFailed() != null) {
                    Map<String, BaseCardDetails> failed3 = processedCards.getFailed();
                    Intrinsics.checkNotNullExpressionValue(failed3, "getFailed(...)");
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
                if (paymentErrorCode != null) {
                    str = paymentErrorCode;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map3, onPaymentAddEditCreditNavigationListener, message, size, str);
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
            if (paymentErrorCode2 != null) {
                str = paymentErrorCode2;
            }
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map4, onPaymentAddEditCreditNavigationListener6, message2, size3, str);
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener7 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener7;
            }
            onPaymentAddEditCreditNavigationListener3.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
        }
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

    private final void loadStates(Country country) {
        rm.g gVar = get_binding();
        if (gVar != null) {
            String stateLabel = getStateLabel(country);
            String stateError = getStateError(country);
            CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            State[] states = creditCardEntryViewModel.getStates(country);
            gVar.creditStateErrorLabel.setText(stateError);
            if (states.length == 0) {
                gVar.creditStatePickerField.setVisibility(8);
                gVar.creditStateErrorLabel.setVisibility(4);
                gVar.creditStateField.setLabel(stateLabel);
                gVar.creditStateField.setErrorMessage(stateError);
                gVar.creditStateField.setVisibility(0);
                return;
            }
            gVar.creditStatePickerField.setLabel(stateLabel);
            gVar.creditStatePickerField.setErrorMessage(stateError);
            DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditStatePickerField;
            Intrinsics.checkNotNull(dpayHyperionPickerTextField, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField<com.disney.wdpro.payments.models.SubContent.State>");
            dpayHyperionPickerTextField.loadContent(states, stateLabel, requireContext());
            gVar.creditStatePickerField.setVisibility(0);
            gVar.creditStatePickerField.hideLabel();
            gVar.creditStateErrorLabel.setVisibility(4);
            gVar.creditStatePickerField.setValidationColor(androidx.core.content.a.getColor(requireContext(), com.disney.wdpro.b.text_hint));
            gVar.creditStateField.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(AddEditCreditCardFragment addEditCreditCardFragment, Session session) throws IOException {
        PaymentViewModel paymentViewModel = addEditCreditCardFragment.payViewModel;
        if (paymentViewModel == null || !paymentViewModel.getSessionLoaded()) {
            return;
        }
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        Guest user = session.getUser();
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        creditCardEntryViewModel.loadData(user, session.getContent());
        addEditCreditCardFragment.createView();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCardFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.onSessionLoaded(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(AddEditCreditCardFragment addEditCreditCardFragment, Throwable th) {
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCardFragment.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            onPaymentAddEditCreditNavigationListener.onSessionLoaded(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            PaymentViewModel paymentViewModel = addEditCreditCardFragment.payViewModel;
            linkedHashMap.put("SESSION_TOKEN", paymentViewModel != null ? paymentViewModel.getSessionToken() : null);
            PaymentViewModel paymentViewModel2 = addEditCreditCardFragment.payViewModel;
            linkedHashMap.put("CLIENT_ID", paymentViewModel2 != null ? paymentViewModel2.getClientId() : null);
            ((com.disney.wdpro.commons.f) addEditCreditCardFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$2(AddEditCreditCardFragment addEditCreditCardFragment, ProcessedCards processedCards) {
        addEditCreditCardFragment.handleProcessedCards(processedCards);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(AddEditCreditCardFragment addEditCreditCardFragment, View view, Session session) {
        PaymentViewModel paymentViewModel = addEditCreditCardFragment.payViewModel;
        if (paymentViewModel == null || !paymentViewModel.getSessionLoaded()) {
            return;
        }
        viewCreated$default(addEditCreditCardFragment, view, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeCreditCard() {
        String cardProductName;
        String strPaymentCopy;
        ContentCopyData contentCopyData;
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        if (!creditCardEntryViewModel.getCardOnFile()) {
            PaymentViewModel paymentViewModel = this.payViewModel;
            if (paymentViewModel != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel3 = null;
                }
                String cardToken = creditCardEntryViewModel3.getPaymentCard().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
                paymentViewModel.removeWalletCard$dpay_ui_release(cardToken);
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener = null;
            }
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel4;
            }
            onPaymentAddEditCreditNavigationListener.onCardsRemoved(creditCardEntryViewModel2.makeDisplayCard$dpay_ui_release());
            return;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (!cardValidator.getShouldShowDeleteConfirmation()) {
            PaymentViewModel paymentViewModel2 = this.payViewModel;
            if (paymentViewModel2 != null) {
                CreditCardEntryViewModel creditCardEntryViewModel5 = this.viewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel5 = null;
                }
                String cardToken2 = creditCardEntryViewModel5.getPaymentCard().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken2, "getCardToken(...)");
                paymentViewModel2.processRemoveWalletCard(cardToken2);
            }
            PaymentViewModel paymentViewModel3 = this.payViewModel;
            if (paymentViewModel3 != null) {
                CreditCardEntryViewModel creditCardEntryViewModel6 = this.viewModel;
                if (creditCardEntryViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel6 = null;
                }
                String cardToken3 = creditCardEntryViewModel6.getPaymentCard().getCardToken();
                Intrinsics.checkNotNullExpressionValue(cardToken3, "getCardToken(...)");
                paymentViewModel3.removeWalletCard$dpay_ui_release(cardToken3);
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener2 = null;
            }
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel7;
            }
            onPaymentAddEditCreditNavigationListener2.onCardsRemoved(creditCardEntryViewModel2.makeDisplayCard$dpay_ui_release());
            return;
        }
        DpayAlertDialog dpayAlertDialog = this.deleteConfirmationAlertDialog;
        if (dpayAlertDialog != null) {
            String deleteConfirmationMessage = cardValidator.getDeleteConfirmationMessage();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CreditCardEntryViewModel creditCardEntryViewModel8 = this.viewModel;
            if (creditCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel8 = null;
            }
            if (((IssuerNameEnum) creditCardEntryViewModel8.getIssuer().getValue()) == null || (contentCopyData = cardValidator.getContentCopyData()) == null) {
                cardProductName = null;
            } else {
                CreditCardEntryViewModel creditCardEntryViewModel9 = this.viewModel;
                if (creditCardEntryViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel9 = null;
                }
                IssuerNameEnum issuer = creditCardEntryViewModel9.getPaymentCard().getIssuer();
                Intrinsics.checkNotNullExpressionValue(issuer, "getIssuer(...)");
                cardProductName = ContentCopyHelperKt.getCardNameFromIssuer$default(contentCopyData, issuer, false, 2, null);
            }
            objectRef.element = cardProductName;
            if (deleteConfirmationMessage != null) {
                if (cardProductName == null) {
                    CreditCardEntryViewModel creditCardEntryViewModel10 = this.viewModel;
                    if (creditCardEntryViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel10 = null;
                    }
                    cardProductName = creditCardEntryViewModel10.getPaymentCard().getCardProductName();
                }
                Intrinsics.checkNotNull(cardProductName);
                String strReplaceFirst$default = StringsKt.replaceFirst$default(deleteConfirmationMessage, PaymentsConstants.ARG_TWO_REPLACE, cardProductName, false, 4, (Object) null);
                CreditCardEntryViewModel creditCardEntryViewModel11 = this.viewModel;
                if (creditCardEntryViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel11 = null;
                }
                String cardDisplayNumber = creditCardEntryViewModel11.getPaymentCard().getCardDisplayNumber();
                Intrinsics.checkNotNullExpressionValue(cardDisplayNumber, "getCardDisplayNumber(...)");
                strPaymentCopy = StringsKt.replaceFirst$default(strReplaceFirst$default, PaymentsConstants.ARG_TWO_REPLACE, StringsKt.replace$default(cardDisplayNumber, "*", "", false, 4, (Object) null), false, 4, (Object) null);
            } else {
                strPaymentCopy = null;
            }
            String deleteConfirmationTitle = cardValidator.getDeleteConfirmationTitle();
            if (deleteConfirmationTitle == null) {
                androidx.fragment.app.r rVarRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                deleteConfirmationTitle = PaymentCopyTextKt.paymentCopy((Context) rVarRequireActivity, "payment_delete_sv_alert_title");
            }
            dpayAlertDialog.setTitle(deleteConfirmationTitle);
            if (strPaymentCopy == null) {
                androidx.fragment.app.r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                strPaymentCopy = PaymentCopyTextKt.paymentCopy((Context) rVarRequireActivity2, "payment_delete_sv_alert_message");
            }
            dpayAlertDialog.setMessage(strPaymentCopy);
            dpayAlertDialog.onClickPositiveBtn(new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.g1
                public final Object invoke() {
                    return AddEditCreditCardFragment.removeCreditCard$lambda$0$2(this.a);
                }
            });
            DpayAlertDialog.createAlertDialog$default(dpayAlertDialog, false, 1, null);
            dpayAlertDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeCreditCard$lambda$0$2(AddEditCreditCardFragment addEditCreditCardFragment) {
        PaymentViewModel paymentViewModel = addEditCreditCardFragment.payViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (paymentViewModel != null) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            String cardToken = creditCardEntryViewModel2.getPaymentCard().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
            paymentViewModel.processRemoveWalletCard(cardToken);
        }
        PaymentViewModel paymentViewModel2 = addEditCreditCardFragment.payViewModel;
        if (paymentViewModel2 != null) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            String cardToken2 = creditCardEntryViewModel3.getPaymentCard().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken2, "getCardToken(...)");
            paymentViewModel2.removeWalletCard$dpay_ui_release(cardToken2);
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = addEditCreditCardFragment.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        CreditCardEntryViewModel creditCardEntryViewModel4 = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            creditCardEntryViewModel = creditCardEntryViewModel4;
        }
        onPaymentAddEditCreditNavigationListener.onCardsRemoved(creditCardEntryViewModel.makeDisplayCard$dpay_ui_release());
        return Unit.INSTANCE;
    }

    private final void setIntroHeaders() {
        Map<String, ?> mobileSdk;
        rm.g gVar = get_binding();
        if (gVar != null) {
            ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
            Object obj = (contentCopyData == null || (mobileSdk = contentCopyData.getMobileSdk()) == null) ? null : mobileSdk.get("creditCardIntro");
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                List listSplit$default = StringsKt.split$default(StringsKt.replace(str, "\\&quot;", "", true), new String[]{"{{br}}"}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    gVar.creditCardUsage.setVisibility(8);
                } else {
                    gVar.creditCardUsage.setText(Html.fromHtml((String) listSplit$default.get(0), 0));
                    gVar.creditCardUsage.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_usage_content"));
                    gVar.creditCardUsage.setVisibility(0);
                    gVar.creditCardUsage.setMovementMethod(LinkMovementMethod.getInstance());
                }
                if (listSplit$default.size() <= 1) {
                    gVar.creditCardUsageExtra.setVisibility(8);
                    return;
                }
                gVar.creditCardUsageExtra.setText((CharSequence) listSplit$default.get(1));
                gVar.creditCardUsageExtra.setVisibility(0);
                gVar.creditCardUsageExtra.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
    }

    private final void updateAddressFields(Address address) {
        Country country;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        rm.g gVar = get_binding();
        if (gVar != null) {
            String addressLine1 = address.getAddressLine1();
            State state = null;
            if (addressLine1 != null && (!StringsKt.isBlank(addressLine1))) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.creditAddressLineOneField;
                if (dpayHyperionContentAwareTextField2 != null) {
                    dpayHyperionContentAwareTextField2.setText(address.getAddressLine1());
                }
                EditText editText = gVar.creditAddressLineOneField.getEditText();
                String addressLine2 = address.getAddressLine1();
                editText.setContentDescription(addressLine2 != null ? new Regex("[0-9](?!$)").replace(addressLine2, "$0 ") : null);
            }
            String addressLine3 = address.getAddressLine2();
            if (addressLine3 != null && (!StringsKt.isBlank(addressLine3))) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.creditAddressLineTwoField;
                if (dpayHyperionContentAwareTextField3 != null) {
                    dpayHyperionContentAwareTextField3.setText(address.getAddressLine2());
                }
                EditText editText2 = gVar.creditAddressLineTwoField.getEditText();
                String addressLine4 = address.getAddressLine2();
                editText2.setContentDescription(addressLine4 != null ? new Regex("[0-9](?!$)").replace(addressLine4, "$0 ") : null);
            }
            String city = address.getCity();
            if (city != null && (!StringsKt.isBlank(city)) && (dpayHyperionContentAwareTextField = gVar.creditCityField) != null) {
                dpayHyperionContentAwareTextField.setText(address.getCity());
            }
            String postalCode = address.getPostalCode();
            if (postalCode != null && (!StringsKt.isBlank(postalCode))) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.creditPostalCodeField;
                if (dpayHyperionContentAwareTextField4 != null) {
                    dpayHyperionContentAwareTextField4.setText(address.getPostalCode());
                }
                EditText editText3 = gVar.creditPostalCodeField.getEditText();
                String postalCode2 = address.getPostalCode();
                editText3.setContentDescription(postalCode2 != null ? new Regex("[0-9](?!$)").replace(postalCode2, "$0 ") : null);
            }
            CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            Country[] countryList = creditCardEntryViewModel.getCountryList();
            if (countryList == null) {
                country = null;
                break;
            }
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
                gVar.creditCountryPickerField.setSelectedEntry(country);
                loadStates(country);
            }
            if (gVar.creditStateField.getVisibility() == 0) {
                gVar.creditStateField.setText(address.getStateProvince());
                return;
            }
            if (country != null) {
                DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditStatePickerField;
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
    }

    private final void updateCreditCardIcons() {
        ImageView imageView;
        rm.g gVar = get_binding();
        if (gVar == null) {
            return;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (!cardValidator.getClientSettingsHelper().isIssuerRestricted()) {
            ImageView imageView2 = gVar.disVisaCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView2, "disVisaCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView2, cardValidator.getCardImages("m").get(PaymentsConstants.DVIS));
            ImageView imageView3 = gVar.visaCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView3, "visaCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView3, cardValidator.getCardImages("m").get(PaymentsConstants.VIS));
            ImageView imageView4 = gVar.amxCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView4, "amxCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView4, cardValidator.getCardImages("m").get(PaymentsConstants.AMX));
            ImageView imageView5 = gVar.masCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView5, "masCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView5, cardValidator.getCardImages("m").get(PaymentsConstants.MAS));
            ImageView imageView6 = gVar.discoverCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView6, "discoverCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView6, cardValidator.getCardImages("m").get(PaymentsConstants.DNN));
            ImageView imageView7 = gVar.dinersCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView7, "dinersCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView7, cardValidator.getCardImages("m").get(PaymentsConstants.DIN));
            ImageView imageView8 = gVar.jpCtyBnkCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView8, "jpCtyBnkCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView8, cardValidator.getCardImages("m").get(PaymentsConstants.JCB));
            ImageView imageView9 = gVar.chnaUnPyCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView9, "chnaUnPyCardIconView");
            ImageDownloaderUtilKt.getIcon(imageView9, cardValidator.getCardImages("m").get(PaymentsConstants.CUP));
            gVar.disVisaCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_disney_visa_card"));
            gVar.visaCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_visa_card"));
            gVar.amxCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_amex_card"));
            gVar.masCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_mastercard_card"));
            gVar.discoverCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_discover_card"));
            gVar.dinersCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_diners_card"));
            gVar.jpCtyBnkCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_jcb_card"));
            gVar.chnaUnPyCardIconView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_unionpay_card"));
            return;
        }
        LinearLayout linearLayout = gVar.cardLogoLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "cardLogoLayout");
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
                ImageView imageView10 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                if (imageView10 != null) {
                    ImageDownloaderUtilKt.getIcon(imageView10, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(0)));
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
    }

    /* JADX WARN: Code duplicated, block: B:119:0x023a  */
    /* JADX WARN: Code duplicated, block: B:213:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x010f A[EDGE_INSN: B:214:0x010f->B:74:0x010f BREAK  A[LOOP:1: B:68:0x00f6->B:72:0x010b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x010b A[LOOP:1: B:68:0x00f6->B:72:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x010e A[EDGE_INSN: B:73:0x010e->B:74:0x010f BREAK  A[LOOP:1: B:68:0x00f6->B:72:0x010b]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0111  */
    private final void viewCreated(View view, boolean loadingFomCamera) {
        CreditCardEntryViewModel creditCardEntryViewModel;
        Country[] countryList;
        Country country;
        int length;
        int i;
        int i2;
        String saveToProfileLabel;
        String saveToProfileSubLabel;
        String saveToProfileDisclaimer;
        PaymentViewModel paymentViewModel;
        String strPaymentCopy;
        Country country2;
        int i3;
        final rm.g gVar = get_binding();
        if (gVar != null) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = null;
            if (!loadingFomCamera) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditSecurityCodeField;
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
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.creditSecurityCodeField;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "creditSecurityCodeField");
                    clearFloatingLabel(dpayHyperionContentAwareTextField2);
                    gVar.creditSecurityCodeField.hideLabel();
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
            if (securityCode != null) {
                if (!StringsKt.isBlank(securityCode)) {
                    gVar.creditSecurityCodeField.setText(securityCode);
                }
                Unit unit = Unit.INSTANCE;
            }
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel7 = null;
            }
            String expirationDate = creditCardEntryViewModel7.getExpirationDate();
            if (expirationDate != null) {
                gVar.expDateField.setText(CardValidator.INSTANCE.addSlashToFourDigitDate(expirationDate));
                checkYearAndMonthValidity();
                Unit unit2 = Unit.INSTANCE;
            }
            CreditCardEntryViewModel creditCardEntryViewModel8 = this.viewModel;
            if (creditCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel8 = null;
            }
            String cardHolderName = creditCardEntryViewModel8.getCardHolderName();
            if (cardHolderName != null) {
                gVar.cardHolderNameField.setText(cardHolderName);
                Unit unit3 = Unit.INSTANCE;
            }
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.viewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel9 = null;
            }
            Address billingAddress = creditCardEntryViewModel9.getBillingAddress();
            if (billingAddress != null) {
                String country3 = billingAddress.getCountry();
                Intrinsics.checkNotNullExpressionValue(country3, "getCountry(...)");
                if (StringsKt.isBlank(country3)) {
                    creditCardEntryViewModel = this.viewModel;
                    if (creditCardEntryViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel = null;
                    }
                    countryList = creditCardEntryViewModel.getCountryList();
                    if (countryList != null) {
                        country = null;
                        break;
                    }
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
                        gVar.creditCountryPickerField.setSelectedEntry(country);
                        changeAddressCountry(country);
                        Unit unit4 = Unit.INSTANCE;
                    }
                } else {
                    CreditCardEntryViewModel creditCardEntryViewModel10 = this.viewModel;
                    if (creditCardEntryViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        creditCardEntryViewModel10 = null;
                    }
                    Country[] countryList2 = creditCardEntryViewModel10.getCountryList();
                    if (countryList2 == null) {
                        country2 = null;
                        break;
                    }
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
                        Unit unit5 = Unit.INSTANCE;
                    }
                }
            } else {
                creditCardEntryViewModel = this.viewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel = null;
                }
                countryList = creditCardEntryViewModel.getCountryList();
                if (countryList != null) {
                    country = null;
                    break;
                }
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
                    gVar.creditCountryPickerField.setSelectedEntry(country);
                    changeAddressCountry(country);
                    Unit unit6 = Unit.INSTANCE;
                }
            }
            CreditCardEntryViewModel creditCardEntryViewModel11 = this.viewModel;
            if (creditCardEntryViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel11 = null;
            }
            String countryCode = creditCardEntryViewModel11.getCountryCode();
            if (countryCode == null || StringsKt.isBlank(countryCode)) {
                gVar.creditCountryCodePicker.setSelectedCountryByCountryCode(Locale.US.getCountry());
            } else {
                DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = gVar.creditCountryCodePicker;
                CreditCardEntryViewModel creditCardEntryViewModel12 = this.viewModel;
                if (creditCardEntryViewModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel12 = null;
                }
                String countryCode2 = creditCardEntryViewModel12.getCountryCode();
                dpayHyperionInternationalPhoneNumberPicker.setSelectedCountryByDialCode(countryCode2 != null ? StringsKt.replace$default(countryCode2, "+", "", false, 4, (Object) null) : null);
            }
            CreditCardEntryViewModel creditCardEntryViewModel13 = this.viewModel;
            if (creditCardEntryViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel13 = null;
            }
            String phoneNumber = creditCardEntryViewModel13.getPhoneNumber();
            if (phoneNumber != null) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.creditPhoneNumberField;
                CreditCardEntryViewModel creditCardEntryViewModel14 = this.viewModel;
                if (creditCardEntryViewModel14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel14 = null;
                }
                dpayHyperionContentAwareTextField3.setText(PhoneNumberUtils.formatNumber(phoneNumber, creditCardEntryViewModel14.getPhoneCountry()));
                EditText editText = gVar.creditPhoneNumberField.getEditText();
                String text = gVar.creditPhoneNumberField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                editText.setContentDescription(new Regex("[0-9](?!$)").replace(text, "$0 "));
                Unit unit7 = Unit.INSTANCE;
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.creditCardNumberField;
            if (dpayHyperionContentAwareTextField4 != null) {
                dpayHyperionContentAwareTextField4.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.f0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        AddEditCreditCardFragment.viewCreated$lambda$0$8(gVar, this, view2, z);
                    }
                });
                Unit unit8 = Unit.INSTANCE;
            }
            gVar.creditSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.n
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$9(this.a, gVar, view2, z);
                }
            });
            gVar.creditSecurityCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.z
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$10(gVar, view2, z);
                }
            });
            gVar.cardHolderNameField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.a0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$11(this.a, gVar, view2, z);
                }
            });
            gVar.creditCountryPickerField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.b0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$12(this.a, gVar, view2, z);
                }
            });
            gVar.expDateField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.c0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$13(gVar, this, view2, z);
                }
            });
            DpayHyperionCheckBox dpayHyperionCheckBox = gVar.creditSaveCardToProfile;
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
                    gVar.creditSaveCardToProfileHint.setPadding(getResources().getDimensionPixelOffset(com.disney.wdpro.c.zero_dimen), getResources().getDimensionPixelOffset(com.disney.wdpro.c.margin_xxlarge), gVar.creditSaveCardToProfileHint.getPaddingRight(), gVar.creditSaveCardToProfileHint.getPaddingBottom());
                    gVar.creditSaveCardToProfileHint.setVisibility(8);
                    gVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
                    i2 = 8;
                } else {
                    gVar.creditSaveCardToProfileHint.setPadding(getResources().getDimensionPixelOffset(com.disney.wdpro.c.margin_xxxlarge), gVar.creditSaveCardToProfileHint.getPaddingTop(), gVar.creditSaveCardToProfileHint.getPaddingRight(), gVar.creditSaveCardToProfileHint.getPaddingBottom());
                    gVar.creditSaveCardToProfileHint.setVisibility(0);
                    gVar.creditSaveCardToProfileDisclaimer.setVisibility(0);
                    i2 = 0;
                }
            } else {
                gVar.creditSaveCardToProfileHint.setPadding(getResources().getDimensionPixelOffset(com.disney.wdpro.c.zero_dimen), getResources().getDimensionPixelOffset(com.disney.wdpro.c.margin_xxlarge), gVar.creditSaveCardToProfileHint.getPaddingRight(), gVar.creditSaveCardToProfileHint.getPaddingBottom());
                gVar.creditSaveCardToProfileHint.setVisibility(8);
                gVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
                i2 = 8;
            }
            dpayHyperionCheckBox.setVisibility(i2);
            DpayHyperionCheckBox dpayHyperionCheckBox2 = gVar.creditSaveCardToProfile;
            CreditCardEntryViewModel creditCardEntryViewModel17 = this.viewModel;
            if (creditCardEntryViewModel17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel17 = null;
            }
            if (creditCardEntryViewModel17.getReplacingCardOnFile()) {
                saveToProfileLabel = CardValidator.INSTANCE.getSaveToProfileLabel();
                if (saveToProfileLabel == null) {
                    saveToProfileLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_replace_card");
                }
            } else {
                saveToProfileLabel = CardValidator.INSTANCE.getSaveToProfileLabel();
                if (saveToProfileLabel == null) {
                    saveToProfileLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile");
                }
            }
            dpayHyperionCheckBox2.setText(saveToProfileLabel);
            TextView textView = gVar.creditSaveCardToProfileHint;
            CreditCardEntryViewModel creditCardEntryViewModel18 = this.viewModel;
            if (creditCardEntryViewModel18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel18 = null;
            }
            CharSequence charSequenceFromHtml = "";
            if (creditCardEntryViewModel18.getEditMode() && CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet()) {
                saveToProfileSubLabel = "";
            } else if (gVar.creditSaveCardToProfile.getVisibility() == 0) {
                saveToProfileSubLabel = CardValidator.INSTANCE.getSaveToProfileSubLabel();
                if (saveToProfileSubLabel == null) {
                    saveToProfileSubLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info");
                }
            } else {
                saveToProfileSubLabel = CardValidator.INSTANCE.getSaveToProfileSubLabel();
                if (saveToProfileSubLabel == null) {
                    saveToProfileSubLabel = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info");
                }
            }
            textView.setText(saveToProfileSubLabel);
            TextView textView2 = gVar.creditSaveCardToProfileDisclaimer;
            CreditCardEntryViewModel creditCardEntryViewModel19 = this.viewModel;
            if (creditCardEntryViewModel19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel19 = null;
            }
            if ((creditCardEntryViewModel19.getEditMode() && CardValidator.INSTANCE.getFinancialSettingsHelper().getShowWallet()) || (gVar.creditSaveCardToProfile.getVisibility() != 0 ? (saveToProfileDisclaimer = CardValidator.INSTANCE.getSaveToProfileDisclaimer()) == null : (saveToProfileDisclaimer = CardValidator.INSTANCE.getSaveToProfileDisclaimer()) == null)) {
                saveToProfileDisclaimer = "";
            }
            textView2.setText(saveToProfileDisclaimer);
            CardValidator cardValidator = CardValidator.INSTANCE;
            String saveToProfileTnC = cardValidator.getSaveToProfileTnC();
            if (saveToProfileTnC != null) {
                TextView textView3 = gVar.creditSaveCardToProfileTnC;
                CreditCardEntryViewModel creditCardEntryViewModel20 = this.viewModel;
                if (creditCardEntryViewModel20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel20 = null;
                }
                if (!creditCardEntryViewModel20.getEditMode() || !cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                    charSequenceFromHtml = gVar.creditSaveCardToProfile.getVisibility() == 0 ? Html.fromHtml(saveToProfileTnC, 0) : Html.fromHtml(saveToProfileTnC, 0);
                }
                textView3.setText(charSequenceFromHtml);
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
                textView3.setVisibility(0);
            }
            DpayHyperionCheckBox dpayHyperionCheckBox3 = gVar.creditSaveCardToProfile;
            CreditCardEntryViewModel creditCardEntryViewModel21 = this.viewModel;
            if (creditCardEntryViewModel21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel21 = null;
            }
            dpayHyperionCheckBox3.setChecked(creditCardEntryViewModel21.isSaveToProfile());
            gVar.creditSaveCardToProfile.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.d0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$15(this.a, compoundButton, z);
                }
            });
            if (cardValidator.getFinancialSettingsHelper().getShowWallet() && cardValidator.getFinancialSettingsHelper().getCreditWalletLimit() == 0) {
                gVar.saveToProfileLayout.setVisibility(8);
            } else if (cardValidator.getFinancialSettingsHelper().getShowWallet() && (paymentViewModel = this.payViewModel) != null && CardHelperKt.cannotAddCCToWallet(paymentViewModel)) {
                gVar.walletLimitPrompt.setVisibility(0);
                LinearLayout linearLayout = gVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "saveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, false, false, 2, (Object) null);
                gVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
                gVar.creditSaveCardToProfileHint.setVisibility(8);
            } else {
                LinearLayout linearLayout2 = gVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "saveToProfileLayout");
                DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, true, false, 2, (Object) null);
                gVar.walletLimitPrompt.setVisibility(8);
            }
            EditText editText2 = gVar.cardHolderNameField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText2, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.e0
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$16(this.a, (String) obj);
                }
            });
            EditText editText3 = gVar.creditSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText3, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText3, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g0
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$17(this.a, (String) obj);
                }
            });
            EditText editText4 = gVar.expDateField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText4, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText4, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h0
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$18(this.a, gVar, (String) obj);
                }
            });
            gVar.expDateField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.q0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i5, KeyEvent keyEvent) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$19(this.a, view2, i5, keyEvent);
                }
            });
            gVar.creditAddressLineOneField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.b1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$20(this.a, gVar, view2, z);
                }
            });
            gVar.creditAddressLineTwoField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.l1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$21(gVar, view2, z);
                }
            });
            gVar.creditCityField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.m1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$22(this.a, gVar, view2, z);
                }
            });
            gVar.creditStateField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.n1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$23(this.a, gVar, view2, z);
                }
            });
            gVar.creditStatePickerField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.o1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$24(this.a, gVar, view2, z);
                }
            });
            gVar.creditPostalCodeField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.p1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$25(this.a, gVar, view2, z);
                }
            });
            gVar.creditPhoneNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.k
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$26(this.a, gVar, view2, z);
                }
            });
            EditText editText5 = gVar.creditAddressLineOneField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText5, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText5, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.l
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$27(gVar, this, (String) obj);
                }
            });
            EditText editText6 = gVar.creditAddressLineTwoField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText6, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText6, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.m
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$28(this.a, (String) obj);
                }
            });
            EditText editText7 = gVar.creditCityField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText7, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText7, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.o
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$29(this.a, (String) obj);
                }
            });
            EditText editText8 = gVar.creditStateField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText8, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText8, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.p
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$30(this.a, (String) obj);
                }
            });
            EditText editText9 = gVar.creditPostalCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText9, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText9, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.q
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$31(gVar, this, (String) obj);
                }
            });
            gVar.creditStatePickerField.addOnEntryChangeListener(new DpayHyperionPickerTextField.OnSelectionChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.r
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.OnSelectionChangeListener
                public final void onSelectionChanged(Object obj) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$32(gVar, this, obj);
                }
            });
            gVar.creditCountryPickerField.addOnEntryChangeListener(new DpayHyperionPickerTextField.OnSelectionChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.s
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.OnSelectionChangeListener
                public final void onSelectionChanged(Object obj) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$33(this.a, gVar, obj);
                }
            });
            EditText editText10 = gVar.creditPhoneNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText10, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText10, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.t
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$34(gVar, this, (String) obj);
                }
            });
            gVar.creditCountryCodePicker.addOnEntryChangeListener(new DpayHyperionInternationalPhoneNumberPicker.OnSelectionChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.v
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.OnSelectionChangeListener
                public final void onSelectionChanged(Object obj) {
                    AddEditCreditCardFragment.viewCreated$lambda$0$35(gVar, this, obj);
                }
            });
            gVar.creditCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.w
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i5, KeyEvent keyEvent) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$36(gVar, textView4, i5, keyEvent);
                }
            });
            gVar.expDateField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.x
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i5, KeyEvent keyEvent) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$37(gVar, textView4, i5, keyEvent);
                }
            });
            gVar.creditPostalCodeField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.y
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i5, KeyEvent keyEvent) {
                    return AddEditCreditCardFragment.viewCreated$lambda$0$38(gVar, textView4, i5, keyEvent);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel22 = this.viewModel;
            if (creditCardEntryViewModel22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel22;
            }
            String expirationDate2 = creditCardEntryViewModel2.getExpirationDate();
            if (expirationDate2 != null) {
                gVar.expDateField.setText(cardValidator.addSlashToFourDigitDate(expirationDate2));
                Unit unit9 = Unit.INSTANCE;
            }
            updateCreditCardIcons();
            setIntroHeaders();
            gVar.creditCardUsage.requestFocus();
            if (cardValidator.getWalletLookupError()) {
                cardValidator.setWalletLookupError(false);
                TextView textView4 = gVar.cardMergeErrorLabel;
                ContentCopyData contentCopyData = cardValidator.getContentCopyData();
                if (contentCopyData == null || (strPaymentCopy = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData, PaymentsConstants.WALLET_INLINE_ERROR)) == null) {
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_card_label");
                }
                textView4.setText(strPaymentCopy);
                textView4.setVisibility(0);
            }
        }
    }

    static /* synthetic */ void viewCreated$default(AddEditCreditCardFragment addEditCreditCardFragment, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        addEditCreditCardFragment.viewCreated(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$10(rm.g gVar, View view, boolean z) {
        if (z) {
            gVar.creditSecurityCodeField.getEditText().setTransformationMethod(null);
        } else {
            gVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$11(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.cardHolderNameErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "cardHolderNameErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.cardHolderNameField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "cardHolderNameField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
        if (z) {
            gVar.cardHolderNameErrorLabel.setText(PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCardFragment, "payment_cardholder_error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$12(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditCountryErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditCountryErrorLabel");
        DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditCountryPickerField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionPickerTextField, "creditCountryPickerField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionPickerTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$13(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, View view, boolean z) {
        if (z) {
            return;
        }
        String text = gVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            gVar.expDateField.setHelperText(PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCardFragment, "payment_exp_date_error"));
            gVar.expDateField.showNotValid(true);
            return;
        }
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
        if (gVar.expDateField.isValid()) {
            return;
        }
        gVar.expDateField.setHelperText(PaymentCopyTextKt.paymentCopy((Fragment) addEditCreditCardFragment, "payment_exp_date_error"));
        gVar.expDateField.showNotValid(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$15(AddEditCreditCardFragment addEditCreditCardFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.doSaveToProfile(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$16(AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "cardHolderName");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateCardHolderName(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$17(AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateSecurityCode(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$18(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        addEditCreditCardFragment.exprTextWatcher(str);
        String text = gVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (listSplit$default.size() > 1) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            creditCardEntryViewModel2.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
            addEditCreditCardFragment.checkYearAndMonthValidity();
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel3 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            creditCardEntryViewModel3.updateExpDate((String) listSplit$default.get(0), "", true);
        }
        CreditCardEntryViewModel creditCardEntryViewModel4 = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            creditCardEntryViewModel = creditCardEntryViewModel4;
        }
        creditCardEntryViewModel.checkFormValidity$dpay_ui_release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$0$19(AddEditCreditCardFragment addEditCreditCardFragment, View view, int i, KeyEvent keyEvent) {
        addEditCreditCardFragment.dateKeyDel = i == 67;
        addEditCreditCardFragment.removingSlash = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$20(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditAddressLineOneErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditAddressLineOneErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditAddressLineOneField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditAddressLineOneField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$21(rm.g gVar, View view, boolean z) {
        if (z) {
            gVar.creditAddressLineTwoErrorLabel.setVisibility(4);
            gVar.creditAddressLineTwoField.updateBackground();
            gVar.creditAddressLineTwoField.clearWithoutAnnouncingAccessibilityError();
        } else {
            gVar.creditAddressLineTwoField.displayValidationStatus();
        }
        if (z || gVar.creditAddressLineTwoField.getEditText().getText().toString().length() != 0) {
            return;
        }
        gVar.creditAddressLineTwoField.hideLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$22(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditCityErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditCityErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditCityField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditCityField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$23(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditStateErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditStateErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditStateField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditStateField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$24(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditStateErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditStateErrorLabel");
        DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditStatePickerField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionPickerTextField, "creditStatePickerField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionPickerTextField, z, false, 8, null);
        gVar.creditStateErrorLabel.setVisibility(4);
        gVar.creditStatePickerField.setValidationColor(androidx.core.content.a.getColor(addEditCreditCardFragment.requireContext(), com.disney.wdpro.b.payment_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$25(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditPostalCodeErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditPostalCodeErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditPostalCodeField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditPostalCodeField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$26(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditPhoneNumberErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditPhoneNumberErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditPhoneNumberField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditPhoneNumberField");
        dismissErrorOnFocus$default(addEditCreditCardFragment, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$27(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        gVar.creditAddressLineOneField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$28(AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$29(AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$30(AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$31(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        gVar.creditPostalCodeField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$32(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, Object obj) {
        if (obj != null) {
            gVar.creditStateErrorLabel.setVisibility(4);
            CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$33(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, Object obj) {
        if (obj == null) {
            gVar.creditCountryErrorLabel.setVisibility(0);
            return;
        }
        addEditCreditCardFragment.changeAddressCountry((Country) obj);
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddress(addEditCreditCardFragment.fullAddress());
        gVar.creditAddressLineOneErrorLabel.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit viewCreated$lambda$0$34(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "it");
        gVar.creditPhoneNumberField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updatePhoneNumber(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$35(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, Object obj) {
        if (obj != null) {
            gVar.creditPhoneNumberField.clearFocus();
            CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = null;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            com.disney.wdpro.support.international_phone_numbers.e eVar = (com.disney.wdpro.support.international_phone_numbers.e) obj;
            creditCardEntryViewModel.updateCountryCode(eVar);
            String strA = eVar.a();
            Locale locale = Locale.US;
            if (Intrinsics.areEqual(strA, locale.getCountry()) || Intrinsics.areEqual(eVar.a(), Locale.CANADA.getCountry())) {
                gVar.creditPhoneNumberField.clearValidators();
                gVar.creditPhoneNumberField.getValidators().add(addEditCreditCardFragment.usCanPhoneValidator);
                gVar.creditPhoneNumberField.setErrorMessage(addEditCreditCardFragment.usCanPhoneValidator.getErrorMessage());
            } else {
                gVar.creditPhoneNumberField.clearValidators();
                gVar.creditPhoneNumberField.getValidators().add(addEditCreditCardFragment.phoneValidator);
                gVar.creditPhoneNumberField.setErrorMessage(addEditCreditCardFragment.phoneValidator.getErrorMessage());
            }
            Editable text = gVar.creditPhoneNumberField.getEditText().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String strReplace = new Regex("[^\\d]").replace(text, "");
            if (Intrinsics.areEqual(eVar.a(), locale.getCountry()) || Intrinsics.areEqual(eVar.a(), Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
            gVar.creditPhoneNumberField.getEditText().setText(strReplace);
            EditText editText = gVar.creditPhoneNumberField.getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher2 = addEditCreditCardFragment.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher2 = null;
            }
            editText.removeTextChangedListener(phoneNumberFormattingTextWatcher2);
            CreditCardEntryViewModel creditCardEntryViewModel2 = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            addEditCreditCardFragment.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(creditCardEntryViewModel2.getPhoneCountry());
            EditText editText2 = gVar.creditPhoneNumberField.getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher3 = addEditCreditCardFragment.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher3 = null;
            }
            editText2.addTextChangedListener(phoneNumberFormattingTextWatcher3);
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher4 = addEditCreditCardFragment.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            } else {
                phoneNumberFormattingTextWatcher = phoneNumberFormattingTextWatcher4;
            }
            phoneNumberFormattingTextWatcher.afterTextChanged(gVar.creditPhoneNumberField.getEditText().getText());
            gVar.creditPhoneNumberField.refreshFloatingLabel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$0$36(rm.g gVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        gVar.expDateField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$0$37(rm.g gVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        gVar.creditSecurityCodeField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewCreated$lambda$0$38(rm.g gVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        gVar.creditPostalCodeField.getEditText().clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$8(rm.g gVar, AddEditCreditCardFragment addEditCreditCardFragment, View view, boolean z) {
        if (!z) {
            String string = gVar.creditCardNumberField.getText().toString();
            CreditCardEntryViewModel creditCardEntryViewModel = addEditCreditCardFragment.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            CreditCardEntryViewModel.getTokenizedCard$default(creditCardEntryViewModel, string, null, 2, null);
            return;
        }
        com.disney.wdpro.support.util.u.i(gVar.creditCardNumberField.getEditText());
        gVar.creditCardNumberField.clear();
        gVar.creditCardNumberErrorLabel.setVisibility(4);
        gVar.creditSecurityCodeField.clear();
        gVar.creditSecurityCodeField.hideLabel();
        gVar.creditSecurityCodeField.updateBackground();
        gVar.creditSecurityCodeErrorLabel.setVisibility(4);
        gVar.scanCardImage.setVisibility(addEditCreditCardFragment.cameraVisibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viewCreated$lambda$0$9(AddEditCreditCardFragment addEditCreditCardFragment, rm.g gVar, View view, boolean z) {
        TextView textView = gVar.creditSecurityCodeErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditSecurityCodeErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditSecurityCodeField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditSecurityCodeField");
        addEditCreditCardFragment.dismissErrorOnFocus(textView, dpayHyperionContentAwareTextField, z, true);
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

    public final void loadData(@Nullable DisplayCard displayCard, @Nullable androidx.fragment.app.r activity) {
        this.inLineView = true;
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (activity != null) {
            this.viewModel = (CreditCardEntryViewModel) androidx.lifecycle.v1.f(activity, getViewModelFactory()).a(CreditCardEntryViewModel.class);
            this.payViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(activity, getPayViewModelFactory()).a(PaymentViewModel.class);
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            creditCardEntryViewModel2.removeCard();
        }
        if (displayCard != null) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            creditCardEntryViewModel3.setEditMode(true);
        }
        Session session = this.session;
        if (session != null) {
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel4;
            }
            Guest user = session.getUser();
            Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
            creditCardEntryViewModel.loadData(user, session.getContent(), displayCard);
        }
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) throws IOException {
        String string;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        EditText editText;
        Editable text;
        androidx.lifecycle.r0<Session> session;
        Session session2;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 303) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (resultCode != -1 || data == null) {
                Map<String, String> map = this.analyticsContextMap;
                PaymentsAnalyticsEvent paymentsAnalyticsEvent = PaymentsAnalyticsEvent.CancelCameraScan;
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
                }
                PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithLinkCatModify(map, paymentsAnalyticsEvent, onPaymentAddEditCreditNavigationListener);
                return;
            }
            BaseIntentTransferable baseIntentTransferable = this.mRecognizerBundle;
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
                LogInstrumentation.e("microBlink-result", "Invalid Results: " + result);
                PaymentViewModel paymentViewModel = this.payViewModel;
                if (paymentViewModel != null) {
                    CardValidator.INSTANCE.sendMicroBlinkErrorLogs(paymentViewModel, result.h().name());
                    return;
                }
                return;
            }
            PaymentViewModel paymentViewModel2 = this.payViewModel;
            if (paymentViewModel2 != null) {
                CardValidator.INSTANCE.sendMicroBlinkLogs(paymentViewModel2, result);
            }
            String strB = result.m().b();
            Intrinsics.checkNotNullExpressionValue(strB, "getOriginalDateString(...)");
            boolean zValidateExpirationDate = CardValidator.INSTANCE.validateExpirationDate(strB);
            String strO = result.o();
            if (strO == null || strO.length() == 0) {
                rm.g gVar = get_binding();
                string = (gVar == null || (dpayHyperionContentAwareTextField = gVar.cardHolderNameField) == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null || (text = editText.getText()) == null) ? null : text.toString();
            } else {
                string = result.o();
            }
            CardDetails.CardDetailsBuilder cardholderName = new CardDetails.CardDetailsBuilder().setCardholderName(string);
            if (!zValidateExpirationDate) {
                strB = "";
            }
            CardDetails.CardDetailsBuilder obtainedFromCamera = cardholderName.setExprDate(strB).setSecurityCode(result.l()).setType(CardTypeEnum.CREDIT_CARD).setObtainedFromCamera(true);
            Map<String, String> map2 = this.analyticsContextMap;
            PaymentsAnalyticsEvent paymentsAnalyticsEvent2 = PaymentsAnalyticsEvent.PaymentCardCaptured;
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                onPaymentAddEditCreditNavigationListener3 = null;
            }
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithLinkCatModify(map2, paymentsAnalyticsEvent2, onPaymentAddEditCreditNavigationListener3);
            PaymentViewModel paymentViewModel3 = this.payViewModel;
            if (paymentViewModel3 == null || (session = paymentViewModel3.getSession()) == null || (session2 = (Session) session.getValue()) == null) {
                return;
            }
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel2;
            }
            Guest user = session2.getUser();
            Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
            Content content = session2.getContent();
            String strK = result.k();
            Intrinsics.checkNotNullExpressionValue(strK, "getCardNumber(...)");
            String strReplace$default = StringsKt.replace$default(strK, " ", "", false, 4, (Object) null);
            CardDetails cardDetailsBuild = obtainedFromCamera.build();
            Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "build(...)");
            creditCardEntryViewModel.loadData(user, content, new DisplayCard(strReplace$default, null, cardDetailsBuild, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 0.0d, false, false, false, false, 2097136, null));
            View view = getView();
            if (view != null) {
                viewCreated(view, true);
            }
        }
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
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
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener");
            }
            parentFragment = onPaymentAddEditCreditNavigationListenerRequireActivity;
        }
        this.onPaymentAddEditCreditNavigationListener = parentFragment;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.viewModel == null) {
            this.viewModel = (CreditCardEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(CreditCardEntryViewModel.class);
        }
        if (this.payViewModel != null) {
            return;
        }
        this.payViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        androidx.lifecycle.r0<Event<ProcessedCards>> processedCards;
        androidx.lifecycle.r0<Throwable> sessionError;
        androidx.lifecycle.r0<Session> session;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditCCFrag", AddEditCreditCardFragment.class.getName());
        this._binding = rm.g.c(inflater, container, false);
        rm.g gVar = get_binding();
        ScrollView scrollViewB = gVar != null ? gVar.b() : null;
        if (!this.formOnly) {
            createView();
            showEditMode();
            return scrollViewB;
        }
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel != null && (session = paymentViewModel.getSession()) != null) {
            session.observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.h1
                public final void onChanged(Object obj) throws IOException {
                    AddEditCreditCardFragment.onCreateView$lambda$0(this.a, (Session) obj);
                }
            });
        }
        PaymentViewModel paymentViewModel2 = this.payViewModel;
        if (paymentViewModel2 != null && (sessionError = paymentViewModel2.getSessionError()) != null) {
            sessionError.observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.i1
                public final void onChanged(Object obj) {
                    AddEditCreditCardFragment.onCreateView$lambda$1(this.a, (Throwable) obj);
                }
            });
        }
        PaymentViewModel paymentViewModel3 = this.payViewModel;
        if (paymentViewModel3 != null && (processedCards = paymentViewModel3.getProcessedCards()) != null) {
            processedCards.observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.j1
                public final Object invoke(Object obj) {
                    return AddEditCreditCardFragment.onCreateView$lambda$2(this.a, (ProcessedCards) obj);
                }
            }));
        }
        return scrollViewB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        androidx.lifecycle.r0<Session> session;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        if (!this.formOnly) {
            viewCreated$default(this, view, false, 2, null);
            return;
        }
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel == null || (session = paymentViewModel.getSession()) == null) {
            return;
        }
        session.observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.u
            public final void onChanged(Object obj) {
                AddEditCreditCardFragment.onViewCreated$lambda$0(this.a, view, (Session) obj);
            }
        });
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void showEditMode() {
        rm.g gVar;
        String creditContentByKey;
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        if (!creditCardEntryViewModel.getEditMode() || (gVar = get_binding()) == null) {
            return;
        }
        int i = 0;
        gVar.creditCardNumberField.setFocusable(false);
        gVar.creditCardNumberField.setEnabled(false);
        gVar.creditCardNumberField.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_disabled);
        gVar.creditCardNumberField.getEditText().setTextColor(androidx.core.content.a.getColor(requireContext(), com.disney.wdpro.b.hyperion_slate_900));
        gVar.creditSaveCardToProfileHint.setVisibility(8);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.deleteConfirmationAlertDialog = new DpayAlertDialog(rVarRequireActivity);
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel3 = null;
            }
            if (creditCardEntryViewModel3.getPaymentCard().getRemovable().booleanValue()) {
                TextView textView = gVar.removeCardButton;
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.k1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.removeCreditCard();
                    }
                });
                textView.setVisibility(0);
                return;
            }
        }
        TextView textView2 = gVar.removeCardButton;
        TextView textView3 = gVar.walletDeletePrompt;
        CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            creditCardEntryViewModel2 = creditCardEntryViewModel4;
        }
        if (creditCardEntryViewModel2.getPaymentCard().getRemovable().booleanValue()) {
            i = 8;
        } else {
            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
            if (contentCopyData != null && (creditContentByKey = ContentCopyHelperKt.getCreditContentByKey(contentCopyData, PaymentsConstants.DELETE_WALLET_WARNING)) != null) {
                gVar.walletDeletePrompt.setText(creditContentByKey);
            }
        }
        textView3.setVisibility(i);
        textView2.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$nameFilter$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$cityFilter$1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$canadaPostalCodeFormatter$1] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$zipCodeFilter$1] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$phoneNumberFilter$1] */
    public AddEditCreditCardFragment(@Nullable Session session, boolean z) {
        this.session = session;
        this.formOnly = z;
        this.analyticsContextMap = new LinkedHashMap();
        this.nameFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$nameFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-';
            }
        };
        this.cityFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$cityFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-' || c == '.';
            }
        };
        this.usCanPhoneValidator = new UsCanadaPhoneValidator();
        this.phoneValidator = new PhoneValidator();
        this.canadaPostalCodeFormatter = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$canadaPostalCodeFormatter$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                rm.g gVar;
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
                EditText editText;
                Editable text;
                String strValueOf = String.valueOf(s);
                if (strValueOf.length() <= 3 || StringsKt.contains$default(strValueOf, " ", false, 2, (Object) null) || (gVar = this.this$0.get_binding()) == null || (dpayHyperionContentAwareTextField = gVar.creditPostalCodeField) == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null || (text = editText.getText()) == null) {
                    return;
                }
                text.insert(3, " ");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        };
        this.zipCodeFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$zipCodeFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isLetter(c) || Character.isDigit(c) || c == ' ' || c == '-';
            }
        };
        this.phoneNumberFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment$phoneNumberFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isDigit(c) || c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
            }
        };
    }

    public /* synthetic */ AddEditCreditCardFragment(Session session, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : session, (i & 2) != 0 ? false : z);
    }
}
