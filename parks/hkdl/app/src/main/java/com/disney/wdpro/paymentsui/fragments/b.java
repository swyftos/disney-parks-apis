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
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField;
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
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.g0;
import t30.h0;
import t30.i0;
import t30.w;
import t30.x;
import t30.y;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b*\n\u008f\u0001\u0092\u0001\u009b\u0001\u009e\u0001¡\u0001\u0018\u00002\u00020\u0001:\u0002®\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0019J1\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u0019J\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\u0019J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b6\u0010-J\u000f\u00107\u001a\u000202H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0002092\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u000209H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u000209H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010\u0019J!\u0010F\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010\b2\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\n2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010P\u001a\u0004\u0018\u00010\u00112\u0006\u0010M\u001a\u00020L2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ)\u0010]\u001a\u00020\n2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\n¢\u0006\u0004\b_\u0010\u0019R\u0018\u0010`\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010y\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u0019\u0010\u007f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0082\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0082\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0082\u0001R&\u0010\u0087\u0001\u001a\u000f\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u0002090\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0019\u0010¦\u0001\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001¨\u0006¯\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/b;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/payments/models/n;", "sessionGiven", "", "displayFormOnly", "<init>", "(Lcom/disney/wdpro/payments/models/n;Z)V", "Lr30/b;", "card", "", "x3", "(Lr30/b;)V", "Lnp/g;", "b", "y3", "(Lnp/g;)V", "Landroid/view/View;", "D3", "()Landroid/view/View;", "view", "loadingFomCamera", "y4", "(Landroid/view/View;Z)V", "t4", "()V", "A3", "k4", "r4", "errorLabel", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionAbstractFloatLabelTextField;", "inputView", "hasFocus", "clearInput", "b4", "(Landroid/view/View;Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionAbstractFloatLabelTextField;ZZ)V", "B3", "Lcom/disney/wdpro/payments/models/m;", "processedCards", "j4", "(Lcom/disney/wdpro/payments/models/m;)V", "x4", "Lf30/c;", "country", "z3", "(Lf30/c;)V", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionFloatLabelTextField;", "input", "C3", "(Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionFloatLabelTextField;)V", "Lcom/disney/wdpro/payments/models/a;", "address", "w4", "(Lcom/disney/wdpro/payments/models/a;)V", "m4", "e4", "()Lcom/disney/wdpro/payments/models/a;", "", "i4", "(Lf30/c;)Ljava/lang/String;", "h4", "date", "d4", "(Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "displayCard", "Landroidx/fragment/app/r;", "activity", "l4", "(Lr30/b;Landroidx/fragment/app/r;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "u4", "_binding", "Lnp/g;", "cameraVisibility", "I", "enableMicroBlink", "Ljava/lang/Boolean;", "Lyg0/b;", "settings", "Lyg0/b;", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "mRecognizerBundle", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "mRecognizer", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "Lcom/disney/wdpro/paymentsui/fragments/b$a;", "onPaymentAddEditCreditNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/b$a;", "Lv30/a;", "viewModel", "Lv30/a;", "Lv30/c;", "payViewModel", "Lv30/c;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "session", "Lcom/disney/wdpro/payments/models/n;", "inLineView", "Z", "dateKeyDel", "removingSlash", "formOnly", "", "analyticsContextMap", "Ljava/util/Map;", "Lt30/p;", "deleteConfirmationAlertDialog", "Lt30/p;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "activePhoneFormatter", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "com/disney/wdpro/paymentsui/fragments/b$m", "nameFilter", "Lcom/disney/wdpro/paymentsui/fragments/b$m;", "com/disney/wdpro/paymentsui/fragments/b$c", "cityFilter", "Lcom/disney/wdpro/paymentsui/fragments/b$c;", "Lt30/i0;", "usCanPhoneValidator", "Lt30/i0;", "Lt30/h0;", "phoneValidator", "Lt30/h0;", "com/disney/wdpro/paymentsui/fragments/b$b", "canadaPostalCodeFormatter", "Lcom/disney/wdpro/paymentsui/fragments/b$b;", "com/disney/wdpro/paymentsui/fragments/b$o", "zipCodeFilter", "Lcom/disney/wdpro/paymentsui/fragments/b$o;", "com/disney/wdpro/paymentsui/fragments/b$n", "phoneNumberFilter", "Lcom/disney/wdpro/paymentsui/fragments/b$n;", "f4", "()Lnp/g;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "g4", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditCreditCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditCreditCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n*L\n1#1,1570:1\n1#2:1571\n25#3,11:1572\n*S KotlinDebug\n*F\n+ 1 AddEditCreditCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment\n*L\n1027#1:1572,11\n*E\n"})
public final class b extends com.disney.wdpro.commons.f {
    private np.g _binding;
    private PhoneNumberFormattingTextWatcher activePhoneFormatter;
    private Map<String, String> analyticsContextMap;
    private int cameraVisibility;
    private final C0028b canadaPostalCodeFormatter;
    private final c cityFilter;
    private boolean dateKeyDel;
    private t30.p deleteConfirmationAlertDialog;
    private Boolean enableMicroBlink;
    private boolean formOnly;
    private boolean inLineView;
    private BlinkCardRecognizer mRecognizer;
    private RecognizerBundle mRecognizerBundle;
    private final m nameFilter;
    private a onPaymentAddEditCreditNavigationListener;
    private v30.c payViewModel;
    private final n phoneNumberFilter;
    private final h0 phoneValidator;
    private boolean removingSlash;
    private com.disney.wdpro.payments.models.n session;
    private yg0.b settings;
    private final i0 usCanPhoneValidator;
    private v30.a viewModel;

    @Inject
    public u1.c viewModelFactory;
    private final o zipCodeFilter;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0006¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/b$a;", "", "Lr30/b;", "displayCard", "", "U", "(Lr30/b;)V", "", "ready", "", "Lr30/a;", "cards", "e", "(ZLjava/util/List;)V", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "Ln30/c;", "event", "", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "removed", "m1", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void U(DisplayCard displayCard);

        void a(n30.c event, Map<String, String> contextMap);

        void d(boolean processed, com.disney.wdpro.payments.models.m cards, Throwable error, boolean canRetry);

        void e(boolean ready, List<BasicCardDetails> cards);

        void f(boolean loaded, Throwable error);

        void m1(DisplayCard removed);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$b", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0028b implements TextWatcher {
        C0028b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            np.g gVar;
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
            EditText editText;
            Editable text;
            String strValueOf = String.valueOf(s);
            if (strValueOf.length() <= 3 || StringsKt.contains$default(strValueOf, " ", false, 2, (Object) null) || (gVar = b.this.get_binding()) == null || (dpayHyperionContentAwareTextField = gVar.creditPostalCodeField) == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null || (text = editText.getText()) == null) {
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
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$c", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends com.disney.wdpro.support.input.filter.d {
        c() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-' || c == '.';
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$d", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class d extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.creditStateErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            if (input == null) {
                return false;
            }
            t30.e eVar = t30.e.INSTANCE;
            eVar.J();
            eVar.J();
            int length = input.length();
            return length >= 0 && length <= 28;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$e", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.expDateErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            return t30.e.INSTANCE.B0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$f", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class f extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.expDateErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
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
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$g", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class g extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.creditCityErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            if (input == null) {
                return false;
            }
            t30.e eVar = t30.e.INSTANCE;
            eVar.J();
            eVar.J();
            int length = input.length();
            return 2 <= length && length <= 28;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$h", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddEditCreditCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditCreditCardFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$createView$1$28\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1570:1\n1#2:1571\n*E\n"})
    public static final class h extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.creditCityErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            if (input != null) {
                return t30.e.INSTANCE.u0(input);
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$i", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class i extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            return t30.e.INSTANCE.t0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$j", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class j extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            return t30.e.INSTANCE.s0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$k", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class k extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            this.$this_apply.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            return t30.e.INSTANCE.r0(input);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$l", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class l extends com.disney.wdpro.support.input.validation.a {
        final /* synthetic */ np.g $this_apply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(np.g gVar, String str) {
            super(str);
            this.$this_apply = gVar;
        }

        public boolean validate(String input) {
            String strReplace$default;
            this.$this_apply.cardHolderNameErrorLabel.setText(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            return (input == null || (strReplace$default = StringsKt.replace$default(input, " ", "", false, 4, (Object) null)) == null || strReplace$default.length() <= 0) ? false : true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$m", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class m extends com.disney.wdpro.support.input.filter.d {
        m() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-';
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$n", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class n extends com.disney.wdpro.support.input.filter.d {
        n() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isDigit(c) || c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/b$o", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class o extends com.disney.wdpro.support.input.filter.d {
        o() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || Character.isDigit(c) || c == ' ' || c == '-';
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        com.disney.wdpro.payments.models.n nVar = null;
        this(nVar, false, 3, nVar);
    }

    private final void A3() {
        Boolean boolValueOf;
        v30.c cVar = this.payViewModel;
        if (cVar != null) {
            t30.e eVar = t30.e.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            boolValueOf = Boolean.valueOf(eVar.e(contextRequireContext, cVar));
        } else {
            boolValueOf = null;
        }
        this.enableMicroBlink = boolValueOf;
        this.cameraVisibility = Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 0 : 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A4(np.g gVar, View view, boolean z) {
        if (z) {
            gVar.creditSecurityCodeField.getEditText().setTransformationMethod(null);
        } else {
            gVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
        }
    }

    private final void B3() {
        np.g gVar = get_binding();
        if (gVar != null) {
            if (gVar.expDateField.C()) {
                v30.a aVar = this.viewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar = null;
                }
                if (!aVar.F()) {
                    gVar.expDateErrorLabel.setText(f0.f(this, "payment_exp_date_error"));
                    gVar.expDateField.setErrorMessage(f0.f(this, "payment_exp_date_error"));
                    gVar.expDateField.L(true);
                    return;
                }
            }
            if (gVar.expDateField.N()) {
                String text = gVar.expDateField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (StringsKt.isBlank(text)) {
                    return;
                }
                gVar.expDateField.setErrorMessage(f0.f(this, "payment_four_digit_year_error"));
                gVar.expDateErrorLabel.setText(f0.f(this, "payment_four_digit_year_error"));
                gVar.expDateField.u();
                gVar.expDateErrorLabel.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.cardHolderNameErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "cardHolderNameErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.cardHolderNameField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "cardHolderNameField");
        c4(bVar, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
        if (z) {
            gVar.cardHolderNameErrorLabel.setText(f0.f(bVar, "payment_cardholder_error"));
        }
    }

    private final void C3(DpayHyperionFloatLabelTextField input) {
        boolean zB = input.B();
        input.setEmptyAllowed(true);
        input.r();
        input.u();
        input.setEmptyAllowed(zB);
        input.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditCountryErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditCountryErrorLabel");
        DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditCountryPickerField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionPickerTextField, "creditCountryPickerField");
        c4(bVar, textView, dpayHyperionPickerTextField, z, false, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x03bc  */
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
    private final View D3() {
        String strF;
        String strReplace$default;
        final np.g gVar = get_binding();
        if (gVar != null) {
            y3(gVar);
            v30.a aVar = null;
            if (this.inLineView) {
                v30.a aVar2 = this.viewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar2 = null;
                }
                aVar2.L().observe(getViewLifecycleOwner(), new com.disney.wdpro.paymentsui.fragments.c(new Function1() { // from class: p30.k0
                    public final Object invoke(Object obj) {
                        return com.disney.wdpro.paymentsui.fragments.b.E3(this.a, gVar, (DisplayCard) obj);
                    }
                }));
            }
            t30.e eVar = t30.e.INSTANCE;
            eVar.n0(4);
            eVar.p();
            gVar.creditSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: p30.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.b.Q3(this.a, view);
                }
            });
            if (this.formOnly) {
                gVar.creditSavePaymentCard.setVisibility(8);
                v30.c cVar = this.payViewModel;
                if (cVar != null) {
                    cVar.j1();
                }
            }
            List<com.disney.wdpro.support.input.validation.e> validators = gVar.creditCardNumberField.getValidators();
            v30.a aVar3 = this.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            validators.add(aVar3.getCreditCardValidator());
            gVar.creditCardNumberField.g(new InputFilter.LengthFilter(19));
            gVar.creditCardNumberField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.z0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.V3(gVar);
                }
            });
            gVar.cardHolderNameField.g(this.nameFilter);
            gVar.cardHolderNameField.g(new InputFilter.LengthFilter(100));
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.cardHolderNameField;
            String strW = eVar.w("cardholderName", "minlength");
            if (strW == null) {
                strW = f0.f(this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField.i(new i(gVar, strW));
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.cardHolderNameField;
            String strW2 = eVar.w("cardholderName", "maxLengthDynamic");
            if (strW2 != null) {
                eVar.J();
                strF = StringsKt.replace$default(strW2, "{{arg}}", "", false, 4, (Object) null);
                if (strF == null) {
                    strF = f0.f(this, "payment_cardholder_error");
                }
            } else {
                strF = f0.f(this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField2.i(new j(gVar, strF));
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.cardHolderNameField;
            String strW3 = eVar.w("cardholderName", "pattern");
            if (strW3 == null) {
                strW3 = f0.f(this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField3.i(new k(gVar, strW3));
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.cardHolderNameField;
            String strW4 = eVar.w("cardholderName", "required");
            if (strW4 == null) {
                strW4 = f0.f(this, "payment_cardholder_error");
            }
            dpayHyperionContentAwareTextField4.i(new l(gVar, strW4));
            gVar.cardHolderNameField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.a1
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.W3(gVar);
                }
            });
            gVar.creditSecurityCodeField.getEditText().setTypeface(Typeface.DEFAULT);
            gVar.creditSecurityCodeField.getEditText().setTransformationMethod(new PasswordTransformationMethod());
            gVar.creditSecurityCodeField.getEditText().setInputType(2);
            gVar.creditSecurityCodeField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
            List<com.disney.wdpro.support.input.validation.e> validators2 = gVar.creditSecurityCodeField.getValidators();
            v30.a aVar4 = this.viewModel;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar4 = null;
            }
            validators2.add(aVar4.getSecurityCodeValidator());
            gVar.creditSecurityCodeField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.c1
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.X3(gVar);
                }
            });
            List<com.disney.wdpro.support.input.validation.e> validators3 = gVar.creditStateField.getValidators();
            v30.a aVar5 = this.viewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar5 = null;
            }
            validators3.add(aVar5.getStateValidator());
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5 = gVar.creditStateField;
            String strW5 = eVar.w("state", "maxLengthDynamic");
            if (strW5 != null) {
                eVar.J();
                strReplace$default = StringsKt.replace$default(strW5, "{{arg}}", "", false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            dpayHyperionContentAwareTextField5.i(new d(gVar, strReplace$default));
            Context activity = getActivity();
            if (activity != null) {
                v30.a aVar6 = this.viewModel;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar6 = null;
                }
                f30.c[] cVarArrO = aVar6.O();
                if (cVarArrO != null) {
                    DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditCountryPickerField;
                    Intrinsics.checkNotNull(dpayHyperionPickerTextField, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField<com.disney.wdpro.payments.models.SubContent.Country>");
                    dpayHyperionPickerTextField.Z(cVarArrO, f0.f(this, "payment_country"), activity);
                }
                v30.a aVar7 = this.viewModel;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar7 = null;
                }
                List<com.disney.wdpro.support.international_phone_numbers.e> listN = aVar7.N();
                if (listN != null) {
                    DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = gVar.creditCountryCodePicker;
                    Intrinsics.checkNotNull(dpayHyperionInternationalPhoneNumberPicker, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker");
                    dpayHyperionInternationalPhoneNumberPicker.Z(listN, f0.f(this, "payment_country_code"));
                }
            }
            gVar.creditCountryPickerField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.d1
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.Y3(gVar);
                }
            });
            if (!eVar.x().q()) {
                gVar.creditContainerHomePhoneNumber.setVisibility(8);
            }
            gVar.creditPhoneNumberField.getEditText().setInputType(3);
            gVar.creditPhoneNumberField.g(this.phoneNumberFilter);
            v30.a aVar8 = this.viewModel;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar8 = null;
            }
            this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(aVar8.getPhoneCountry());
            EditText editText = gVar.creditPhoneNumberField.getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = this.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher = null;
            }
            editText.addTextChangedListener(phoneNumberFormattingTextWatcher);
            gVar.creditPhoneNumberField.h(new View.OnFocusChangeListener() { // from class: p30.e1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.Z3(gVar, this, view, z);
                }
            });
            gVar.expDateField.getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
            gVar.expDateField.i(new e(gVar, f0.f(this, "payment_exp_month_error")));
            gVar.expDateField.i(new f(gVar, f0.f(this, "payment_four_digit_year_error")));
            gVar.creditAddressLineOneField.g(new InputFilter.LengthFilter(30));
            gVar.creditAddressLineTwoField.g(new InputFilter.LengthFilter(30));
            gVar.creditAddressLineOneField.i(new com.disney.wdpro.support.input.validation.e() { // from class: p30.f1
                public final boolean validate(String str) {
                    return com.disney.wdpro.paymentsui.fragments.b.a4(str);
                }
            });
            gVar.creditAddressLineTwoField.i(new com.disney.wdpro.support.input.validation.e() { // from class: p30.g1
                public final boolean validate(String str) {
                    return com.disney.wdpro.paymentsui.fragments.b.G3(str);
                }
            });
            gVar.creditAddressLineOneField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.h1
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.H3(gVar);
                }
            });
            gVar.creditAddressLineTwoField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.l0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.I3(gVar);
                }
            });
            gVar.creditCityField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.m0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.J3(gVar);
                }
            });
            gVar.creditStateField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.n0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.K3(gVar);
                }
            });
            gVar.creditStatePickerField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.o0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.L3(gVar);
                }
            });
            gVar.creditPhoneNumberField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.p0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.M3(gVar);
                }
            });
            gVar.creditPostalCodeField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.r0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.N3(gVar);
                }
            });
            gVar.expDateField.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: p30.s0
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
                public final void a() {
                    com.disney.wdpro.paymentsui.fragments.b.O3(gVar);
                }
            });
            gVar.creditCityField.g(new InputFilter.LengthFilter(28));
            gVar.creditCityField.g(this.cityFilter);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField6 = gVar.creditCityField;
            String strW6 = eVar.w("city", "minlength");
            if (strW6 == null) {
                strW6 = f0.f(this, "payment_city_length_error");
            }
            dpayHyperionContentAwareTextField6.i(new g(gVar, strW6));
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField7 = gVar.creditCityField;
            String strW7 = eVar.w("city", "required");
            if (strW7 == null) {
                strW7 = f0.f(this, "payment_city_error");
            }
            dpayHyperionContentAwareTextField7.i(new h(gVar, strW7));
            List<com.disney.wdpro.support.input.validation.e> validators4 = gVar.creditPostalCodeField.getValidators();
            v30.a aVar9 = this.viewModel;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar9 = null;
            }
            validators4.add(aVar9.getPostalCodeValidator());
            gVar.creditPostalCodeField.g(new InputFilter.LengthFilter(10));
            gVar.creditCountryPickerField.setClearButtonEnable(false);
            i0 i0Var = this.usCanPhoneValidator;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            i0Var.setErrorMessage(f0.d(contextRequireContext, "payment_phone_num_error_us_can"));
            h0 h0Var = this.phoneValidator;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            h0Var.setErrorMessage(f0.d(contextRequireContext2, "payment_phone_num_error"));
            v30.a aVar10 = this.viewModel;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar10 = null;
            }
            if (Intrinsics.areEqual(aVar10.getPhoneCountry(), Locale.US.getCountry())) {
                gVar.creditPhoneNumberField.getValidators().add(this.usCanPhoneValidator);
                gVar.creditPhoneNumberField.setErrorMessage(this.usCanPhoneValidator.getErrorMessage());
            } else {
                v30.a aVar11 = this.viewModel;
                if (aVar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar11 = null;
                }
                if (Intrinsics.areEqual(aVar11.getPhoneCountry(), Locale.CANADA.getCountry())) {
                    gVar.creditPhoneNumberField.getValidators().add(this.usCanPhoneValidator);
                    gVar.creditPhoneNumberField.setErrorMessage(this.usCanPhoneValidator.getErrorMessage());
                } else {
                    gVar.creditPhoneNumberField.getValidators().add(this.phoneValidator);
                    gVar.creditPhoneNumberField.setErrorMessage(this.phoneValidator.getErrorMessage());
                }
            }
            v30.a aVar12 = this.viewModel;
            if (aVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar12 = null;
            }
            aVar12.h0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.t0
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.P3(gVar, this, (Throwable) obj);
                }
            });
            v30.a aVar13 = this.viewModel;
            if (aVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar13 = null;
            }
            aVar13.R().observe(getViewLifecycleOwner(), new s0() { // from class: p30.u0
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.R3(gVar, this, (String) obj);
                }
            });
            v30.a aVar14 = this.viewModel;
            if (aVar14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar14 = null;
            }
            aVar14.T().observe(getViewLifecycleOwner(), new s0() { // from class: p30.v0
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.S3(gVar, this, (g30.b) obj);
                }
            });
            v30.a aVar15 = this.viewModel;
            if (aVar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar = aVar15;
            }
            aVar.Z().observe(getViewLifecycleOwner(), new s0() { // from class: p30.x0
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.T3(this.a, gVar, (Boolean) obj);
                }
            });
            LinearLayout linearLayout = gVar.scanCardImage;
            A3();
            linearLayout.setVisibility(this.cameraVisibility);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: p30.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.b.U3(this.a, view);
                }
            });
        }
        return getView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D4(np.g gVar, b bVar, View view, boolean z) {
        if (z) {
            return;
        }
        String text = gVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            gVar.expDateField.setHelperText(f0.f(bVar, "payment_exp_date_error"));
            gVar.expDateField.L(true);
            return;
        }
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.G0((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
        if (gVar.expDateField.C()) {
            return;
        }
        gVar.expDateField.setHelperText(f0.f(bVar, "payment_exp_date_error"));
        gVar.expDateField.L(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E3(final b bVar, np.g gVar, DisplayCard displayCard) {
        if (displayCard != null) {
            final v30.c cVar = bVar.payViewModel;
            if (cVar != null) {
                cVar.j1();
                t30.d.c(displayCard);
                cVar.y0().observe(bVar.getViewLifecycleOwner(), new com.disney.wdpro.paymentsui.fragments.c(new Function1() { // from class: p30.j1
                    public final Object invoke(Object obj) {
                        return com.disney.wdpro.paymentsui.fragments.b.F3(this.a, cVar, (Boolean) obj);
                    }
                }));
                v30.c.L(cVar, displayCard, false, false, 6, null);
            } else {
                bVar.x3(displayCard);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E4(b bVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.I(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F3(b bVar, v30.c cVar, Boolean bool) {
        if (bool != null) {
            a aVar = bVar.onPaymentAddEditCreditNavigationListener;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                aVar = null;
            }
            aVar.e(bool.booleanValue(), cVar.T());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F4(b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "cardHolderName");
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.E0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G3(String str) {
        return t30.e.INSTANCE.C0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G4(b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.J0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H3(np.g gVar) {
        gVar.creditAddressLineOneErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H4(b bVar, np.g gVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        bVar.d4(str);
        String text = gVar.expDateField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
        v30.a aVar = null;
        if (listSplit$default.size() > 1) {
            v30.a aVar2 = bVar.viewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar2 = null;
            }
            aVar2.G0((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
            bVar.B3();
        } else {
            v30.a aVar3 = bVar.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            aVar3.G0((String) listSplit$default.get(0), "", true);
        }
        v30.a aVar4 = bVar.viewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar = aVar4;
        }
        aVar.G();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I3(np.g gVar) {
        gVar.creditAddressLineTwoErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I4(b bVar, View view, int i2, KeyEvent keyEvent) {
        bVar.dateKeyDel = i2 == 67;
        bVar.removingSlash = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(np.g gVar) {
        gVar.creditCityErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditAddressLineOneErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditAddressLineOneErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditAddressLineOneField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditAddressLineOneField");
        c4(bVar, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K3(np.g gVar) {
        gVar.creditStateErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K4(np.g gVar, View view, boolean z) {
        if (z) {
            gVar.creditAddressLineTwoErrorLabel.setVisibility(4);
            gVar.creditAddressLineTwoField.M();
            gVar.creditAddressLineTwoField.r();
        } else {
            gVar.creditAddressLineTwoField.u();
        }
        if (z || gVar.creditAddressLineTwoField.getEditText().getText().toString().length() != 0) {
            return;
        }
        gVar.creditAddressLineTwoField.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(np.g gVar) {
        gVar.creditStateErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditCityErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditCityErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditCityField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditCityField");
        c4(bVar, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M3(np.g gVar) {
        gVar.creditPhoneNumberErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditStateErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditStateErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditStateField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditStateField");
        c4(bVar, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N3(np.g gVar) {
        gVar.creditPostalCodeErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditStateErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditStateErrorLabel");
        DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditStatePickerField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionPickerTextField, "creditStatePickerField");
        c4(bVar, textView, dpayHyperionPickerTextField, z, false, 8, null);
        gVar.creditStateErrorLabel.setVisibility(4);
        gVar.creditStatePickerField.setValidationColor(androidx.core.content.a.getColor(bVar.requireContext(), pm.b.payment_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(np.g gVar) {
        gVar.expDateErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditPostalCodeErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditPostalCodeErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditPostalCodeField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditPostalCodeField");
        c4(bVar, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P3(np.g gVar, b bVar, Throwable th) {
        if (th != null) {
            gVar.scanCardImage.setVisibility(bVar.cameraVisibility);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) bVar).crashHelper.recordCustomEvent("Failed to Tokenize CC", "Tokenize failure", linkedHashMap);
            gVar.creditCardNumberField.L(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P4(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditPhoneNumberErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditPhoneNumberErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditPhoneNumberField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditPhoneNumberField");
        c4(bVar, textView, dpayHyperionContentAwareTextField, z, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(b bVar, View view) {
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q4(np.g gVar, b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        gVar.creditAddressLineOneField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.C0(bVar.e4());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R3(np.g gVar, b bVar, String str) {
        v30.c cVar;
        if (str != null) {
            gVar.creditCardNumberField.setText(str);
            gVar.creditCardNumberField.getEditText().setSelection(str.length());
            v30.a aVar = bVar.viewModel;
            v30.a aVar2 = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            if (!aVar.getEditMode() && (cVar = bVar.payViewModel) != null) {
                v30.a aVar3 = bVar.viewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar3 = null;
                }
                if (x.c(cVar, aVar3)) {
                    v30.a aVar4 = bVar.viewModel;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        aVar2 = aVar4;
                    }
                    aVar2.y0(true);
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditCardNumberField;
                    TextView textView = gVar.creditCardNumberErrorLabel;
                    t30.e.INSTANCE.p();
                    Context contextRequireContext = bVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    textView.setText(f0.d(contextRequireContext, "payment_duplicate_error"));
                    dpayHyperionContentAwareTextField.L(true);
                    return;
                }
            }
            v30.a aVar5 = bVar.viewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar5 = null;
            }
            aVar5.y0(false);
            gVar.creditCardNumberField.setHelperText(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R4(b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.C0(bVar.e4());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(np.g gVar, b bVar, g30.b bVar2) {
        if (bVar2 == null) {
            gVar.scanCardImage.setVisibility(bVar.cameraVisibility);
            return;
        }
        gVar.scanCardImage.setVisibility(8);
        gVar.creditSecurityCodeField.getEditText().setFilters(bVar2 == g30.b.AMX ? new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)} : new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        bVar.w4(bVar.e4());
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S4(b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.C0(bVar.e4());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T3(b bVar, np.g gVar, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!bVar.formOnly) {
                gVar.creditSavePaymentCard.setEnabled(zBooleanValue);
                return;
            }
            a aVar = null;
            v30.a aVar2 = null;
            if (zBooleanValue) {
                v30.a aVar3 = bVar.viewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    aVar2 = aVar3;
                }
                aVar2.x0();
                return;
            }
            a aVar4 = bVar.onPaymentAddEditCreditNavigationListener;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                aVar = aVar4;
            }
            aVar.e(false, CollectionsKt.emptyList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T4(b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.C0(bVar.e4());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(b bVar, View view) {
        a aVar = bVar.onPaymentAddEditCreditNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.AddCard_Scan, MapsKt.emptyMap());
        if (bVar.enableMicroBlink == null) {
            bVar.A3();
        }
        if (Intrinsics.areEqual(bVar.enableMicroBlink, Boolean.TRUE)) {
            LogInstrumentation.d("MicroBlink", "BlinkCard is supported!");
            bVar.k4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U4(np.g gVar, b bVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        gVar.creditPostalCodeField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.C0(bVar.e4());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V3(np.g gVar) {
        gVar.creditCardNumberErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V4(np.g gVar, b bVar, Object obj) {
        if (obj != null) {
            gVar.creditStateErrorLabel.setVisibility(4);
            v30.a aVar = bVar.viewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            aVar.C0(bVar.e4());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W3(np.g gVar) {
        gVar.cardHolderNameErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W4(b bVar, np.g gVar, Object obj) {
        if (obj == null) {
            gVar.creditCountryErrorLabel.setVisibility(0);
            return;
        }
        bVar.z3((f30.c) obj);
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.C0(bVar.e4());
        gVar.creditAddressLineOneErrorLabel.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X3(np.g gVar) {
        gVar.creditSecurityCodeErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X4(np.g gVar, b bVar, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "it");
        gVar.creditPhoneNumberField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.I0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(np.g gVar) {
        gVar.creditCountryErrorLabel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y4(np.g gVar, b bVar, Object obj) {
        if (obj != null) {
            gVar.creditPhoneNumberField.clearFocus();
            v30.a aVar = bVar.viewModel;
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            com.disney.wdpro.support.international_phone_numbers.e eVar = (com.disney.wdpro.support.international_phone_numbers.e) obj;
            aVar.F0(eVar);
            String strA = eVar.a();
            Locale locale = Locale.US;
            if (Intrinsics.areEqual(strA, locale.getCountry()) || Intrinsics.areEqual(eVar.a(), Locale.CANADA.getCountry())) {
                gVar.creditPhoneNumberField.q();
                gVar.creditPhoneNumberField.getValidators().add(bVar.usCanPhoneValidator);
                gVar.creditPhoneNumberField.setErrorMessage(bVar.usCanPhoneValidator.getErrorMessage());
            } else {
                gVar.creditPhoneNumberField.q();
                gVar.creditPhoneNumberField.getValidators().add(bVar.phoneValidator);
                gVar.creditPhoneNumberField.setErrorMessage(bVar.phoneValidator.getErrorMessage());
            }
            Editable text = gVar.creditPhoneNumberField.getEditText().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String strReplace = new Regex("[^\\d]").replace(text, "");
            if (Intrinsics.areEqual(eVar.a(), locale.getCountry()) || Intrinsics.areEqual(eVar.a(), Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
            gVar.creditPhoneNumberField.getEditText().setText(strReplace);
            EditText editText = gVar.creditPhoneNumberField.getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher2 = bVar.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher2 = null;
            }
            editText.removeTextChangedListener(phoneNumberFormattingTextWatcher2);
            v30.a aVar2 = bVar.viewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar2 = null;
            }
            bVar.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(aVar2.getPhoneCountry());
            EditText editText2 = gVar.creditPhoneNumberField.getEditText();
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher3 = bVar.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
                phoneNumberFormattingTextWatcher3 = null;
            }
            editText2.addTextChangedListener(phoneNumberFormattingTextWatcher3);
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher4 = bVar.activePhoneFormatter;
            if (phoneNumberFormattingTextWatcher4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            } else {
                phoneNumberFormattingTextWatcher = phoneNumberFormattingTextWatcher4;
            }
            phoneNumberFormattingTextWatcher.afterTextChanged(gVar.creditPhoneNumberField.getEditText().getText());
            gVar.creditPhoneNumberField.E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    public static final void Z3(np.g gVar, b bVar, View view, boolean z) {
        Editable text;
        if (z || (text = gVar.creditPhoneNumberField.getEditText().getText()) == null || text.length() == 0) {
            return;
        }
        String strReplace = new Regex("[^\\d]").replace(text, "");
        v30.a aVar = bVar.viewModel;
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        if (Intrinsics.areEqual(aVar.getPhoneCountry(), Locale.US.getCountry())) {
            strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
        } else {
            v30.a aVar2 = bVar.viewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar2 = null;
            }
            if (Intrinsics.areEqual(aVar2.getPhoneCountry(), Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
        }
        gVar.creditPhoneNumberField.getEditText().setText(strReplace);
        EditText editText = gVar.creditPhoneNumberField.getEditText();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher2 = bVar.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            phoneNumberFormattingTextWatcher2 = null;
        }
        editText.removeTextChangedListener(phoneNumberFormattingTextWatcher2);
        v30.a aVar3 = bVar.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar3 = null;
        }
        bVar.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(aVar3.getPhoneCountry());
        EditText editText2 = gVar.creditPhoneNumberField.getEditText();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher3 = bVar.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
            phoneNumberFormattingTextWatcher3 = null;
        }
        editText2.addTextChangedListener(phoneNumberFormattingTextWatcher3);
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher4 = bVar.activePhoneFormatter;
        if (phoneNumberFormattingTextWatcher4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activePhoneFormatter");
        } else {
            phoneNumberFormattingTextWatcher = phoneNumberFormattingTextWatcher4;
        }
        phoneNumberFormattingTextWatcher.afterTextChanged(gVar.creditPhoneNumberField.getEditText().getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z4(np.g gVar, TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 5 && i2 != 6) {
            return false;
        }
        gVar.expDateField.getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a4(String str) {
        return t30.e.INSTANCE.p0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a5(np.g gVar, TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 5 && i2 != 6) {
            return false;
        }
        gVar.creditSecurityCodeField.getEditText().requestFocus();
        return false;
    }

    private final void b4(View errorLabel, DpayHyperionAbstractFloatLabelTextField inputView, boolean hasFocus, boolean clearInput) {
        if (!hasFocus) {
            inputView.u();
            return;
        }
        errorLabel.setVisibility(4);
        inputView.M();
        if (clearInput) {
            inputView.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b5(np.g gVar, TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 5 && i2 != 6) {
            return false;
        }
        gVar.creditPostalCodeField.getEditText().clearFocus();
        return false;
    }

    static /* synthetic */ void c4(b bVar, View view, DpayHyperionAbstractFloatLabelTextField dpayHyperionAbstractFloatLabelTextField, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        bVar.b4(view, dpayHyperionAbstractFloatLabelTextField, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c5(np.g gVar, b bVar, View view, boolean z) {
        if (!z) {
            String string = gVar.creditCardNumberField.getText().toString();
            v30.a aVar = bVar.viewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            v30.a.j0(aVar, string, null, 2, null);
            return;
        }
        v80.s.i(gVar.creditCardNumberField.getEditText());
        gVar.creditCardNumberField.o();
        gVar.creditCardNumberErrorLabel.setVisibility(4);
        gVar.creditSecurityCodeField.o();
        gVar.creditSecurityCodeField.x();
        gVar.creditSecurityCodeField.M();
        gVar.creditSecurityCodeErrorLabel.setVisibility(4);
        gVar.scanCardImage.setVisibility(bVar.cameraVisibility);
    }

    private final void d4(String date) {
        np.g gVar = get_binding();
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
                String strB = t30.e.INSTANCE.b(date);
                gVar.expDateField.getEditText().setText(strB);
                gVar.expDateField.getEditText().setSelection(strB.length());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d5(b bVar, np.g gVar, View view, boolean z) {
        TextView textView = gVar.creditSecurityCodeErrorLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "creditSecurityCodeErrorLabel");
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditSecurityCodeField;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditSecurityCodeField");
        bVar.b4(textView, dpayHyperionContentAwareTextField, z, true);
    }

    private final com.disney.wdpro.payments.models.a e4() {
        String strA;
        DpayHyperionPickerTextField dpayHyperionPickerTextField;
        DpayHyperionPickerTextField dpayHyperionPickerTextField2;
        String strA2;
        DpayHyperionPickerTextField dpayHyperionPickerTextField3;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        DpayHyperionPickerTextField dpayHyperionPickerTextField4;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField6;
        np.g gVar = get_binding();
        String text = null;
        String strValueOf = String.valueOf((gVar == null || (dpayHyperionContentAwareTextField6 = gVar.creditPostalCodeField) == null) ? null : dpayHyperionContentAwareTextField6.getText());
        np.g gVar2 = get_binding();
        if (gVar2 == null || (dpayHyperionContentAwareTextField4 = gVar2.creditStateField) == null || dpayHyperionContentAwareTextField4.getVisibility() != 0) {
            np.g gVar3 = get_binding();
            if (((gVar3 == null || (dpayHyperionPickerTextField2 = gVar3.creditStatePickerField) == null) ? null : dpayHyperionPickerTextField2.getSelectedEntry()) == null) {
                strA = null;
            } else {
                np.g gVar4 = get_binding();
                Object selectedEntry = (gVar4 == null || (dpayHyperionPickerTextField = gVar4.creditStatePickerField) == null) ? null : dpayHyperionPickerTextField.getSelectedEntry();
                Intrinsics.checkNotNull(selectedEntry, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.State");
                strA = ((f30.d) selectedEntry).a();
            }
        } else {
            np.g gVar5 = get_binding();
            strA = String.valueOf((gVar5 == null || (dpayHyperionContentAwareTextField5 = gVar5.creditStateField) == null) ? null : dpayHyperionContentAwareTextField5.getText());
        }
        np.g gVar6 = get_binding();
        String strValueOf2 = String.valueOf((gVar6 == null || (dpayHyperionContentAwareTextField3 = gVar6.creditAddressLineOneField) == null) ? null : dpayHyperionContentAwareTextField3.getText());
        np.g gVar7 = get_binding();
        String strValueOf3 = String.valueOf((gVar7 == null || (dpayHyperionContentAwareTextField2 = gVar7.creditAddressLineTwoField) == null) ? null : dpayHyperionContentAwareTextField2.getText());
        np.g gVar8 = get_binding();
        if (((gVar8 == null || (dpayHyperionPickerTextField4 = gVar8.creditCountryPickerField) == null) ? null : dpayHyperionPickerTextField4.getSelectedEntry()) == null) {
            strA2 = null;
        } else {
            np.g gVar9 = get_binding();
            Object selectedEntry2 = (gVar9 == null || (dpayHyperionPickerTextField3 = gVar9.creditCountryPickerField) == null) ? null : dpayHyperionPickerTextField3.getSelectedEntry();
            Intrinsics.checkNotNull(selectedEntry2, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            strA2 = ((f30.c) selectedEntry2).a();
        }
        np.g gVar10 = get_binding();
        if (gVar10 != null && (dpayHyperionContentAwareTextField = gVar10.creditCityField) != null) {
            text = dpayHyperionContentAwareTextField.getText();
        }
        return new com.disney.wdpro.payments.models.a(strValueOf, strA, strValueOf2, strValueOf3, strA2, String.valueOf(text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f4, reason: from getter */
    public final np.g get_binding() {
        return this._binding;
    }

    private final String h4(f30.c country) {
        String strA = country.a();
        if (Intrinsics.areEqual(strA, Locale.US.getCountry())) {
            return f0.f(this, "payment_state_error");
        }
        if (Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
            return f0.f(this, "payment_province_error");
        }
        t30.e.INSTANCE.p();
        return f0.f(this, "payment_addr_line_error");
    }

    private final String i4(f30.c country) {
        String strA = country.a();
        if (Intrinsics.areEqual(strA, Locale.US.getCountry())) {
            return f0.f(this, "payment_state");
        }
        if (Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
            return f0.f(this, "payment_province");
        }
        return Intrinsics.areEqual(strA, Locale.UK.getCountry()) ? f0.f(this, "payment_county") : f0.f(this, "payment_territory");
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
    private final void j4(com.disney.wdpro.payments.models.m processedCards) {
        List<DisplayCard> listR0;
        Map<String, com.disney.wdpro.payments.models.b> mapD;
        Error errorB;
        a aVar;
        String message;
        v30.c cVar;
        int size;
        v30.c cVar2;
        String strU0;
        a aVar2;
        List<DisplayCard> listR1;
        v30.c cVar3;
        List<DisplayCard> arrayList;
        List<DisplayCard> listR2;
        List<DisplayCard> arrayList2;
        Map<String, com.disney.wdpro.payments.models.b> mapB;
        if (processedCards != null) {
            Object obj = processedCards.c().get("code");
            int size2 = 0;
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, 1) : false;
            a aVar3 = null;
            if ((processedCards.b() == null || (mapB = processedCards.b()) == null || mapB.isEmpty()) && (processedCards.d() == null || (mapD = processedCards.d()) == null || mapD.isEmpty())) {
                a aVar4 = this.onPaymentAddEditCreditNavigationListener;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    aVar4 = null;
                }
                aVar4.d(true, processedCards, null, !zAreEqual);
                Map<String, String> map = this.analyticsContextMap;
                v30.c cVar4 = this.payViewModel;
                if (cVar4 != null && (listR0 = cVar4.r0()) != null) {
                    size2 = listR0.size();
                }
                a aVar5 = this.onPaymentAddEditCreditNavigationListener;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    aVar3 = aVar5;
                }
                g0.C(map, size2, aVar3);
                return;
            }
            if (processedCards.b() == null) {
                if (processedCards.d() != null) {
                    Map<String, com.disney.wdpro.payments.models.b> mapD2 = processedCards.d();
                    Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                }
                errorB = x.b(new r30.c(null, null, 3, null), processedCards, null);
                if (errorB == null) {
                    r30.c cVar5 = new r30.c(null, null, 3, null);
                    Context context = getContext();
                    cVar3 = this.payViewModel;
                    if (cVar3 != null) {
                        arrayList = new ArrayList<>();
                    } else {
                        arrayList = new ArrayList<>();
                    }
                    errorB = x.a(cVar5, context, processedCards, arrayList, null);
                }
                Map<String, String> map2 = this.analyticsContextMap;
                aVar = this.onPaymentAddEditCreditNavigationListener;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    aVar = null;
                }
                if (errorB != null) {
                    message = errorB.getMessage();
                } else {
                    message = null;
                }
                cVar = this.payViewModel;
                if (cVar != null) {
                    size = 0;
                } else {
                    size = 0;
                }
                cVar2 = this.payViewModel;
                if (cVar2 != null) {
                    strU0 = cVar2.u0(zAreEqual, true);
                } else {
                    strU0 = null;
                }
                g0.I(map2, aVar, message, size, strU0 != null ? strU0 : "500");
                aVar2 = this.onPaymentAddEditCreditNavigationListener;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    aVar3 = aVar2;
                }
                aVar3.d(false, processedCards, errorB, !zAreEqual);
                return;
            }
            Map<String, com.disney.wdpro.payments.models.b> mapB2 = processedCards.b();
            Intrinsics.checkNotNullExpressionValue(mapB2, "getDeclined(...)");
            if (mapB2.isEmpty()) {
                if (processedCards.d() != null) {
                    Map<String, com.disney.wdpro.payments.models.b> mapD3 = processedCards.d();
                    Intrinsics.checkNotNullExpressionValue(mapD3, "getFailed(...)");
                }
                errorB = x.b(new r30.c(null, null, 3, null), processedCards, null);
                if (errorB == null) {
                    r30.c cVar6 = new r30.c(null, null, 3, null);
                    Context context2 = getContext();
                    cVar3 = this.payViewModel;
                    if (cVar3 != null || (arrayList = cVar3.r0()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    errorB = x.a(cVar6, context2, processedCards, arrayList, null);
                }
                Map<String, String> map3 = this.analyticsContextMap;
                aVar = this.onPaymentAddEditCreditNavigationListener;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    aVar = null;
                }
                if (errorB != null) {
                    message = errorB.getMessage();
                } else {
                    message = null;
                }
                cVar = this.payViewModel;
                if (cVar != null || (listR1 = cVar.r0()) == null) {
                    size = 0;
                } else {
                    size = listR1.size();
                }
                cVar2 = this.payViewModel;
                if (cVar2 != null) {
                    strU0 = cVar2.u0(zAreEqual, true);
                } else {
                    strU0 = null;
                }
                g0.I(map3, aVar, message, size, strU0 != null ? strU0 : "500");
                aVar2 = this.onPaymentAddEditCreditNavigationListener;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    aVar3 = aVar2;
                }
                aVar3.d(false, processedCards, errorB, !zAreEqual);
                return;
            }
            Error errorB2 = x.b(new r30.c(null, null, 3, null), processedCards, null);
            if (errorB2 == null) {
                r30.c cVar7 = new r30.c(null, null, 3, null);
                Context context3 = getContext();
                v30.c cVar8 = this.payViewModel;
                if (cVar8 == null || (arrayList2 = cVar8.r0()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                errorB2 = x.a(cVar7, context3, processedCards, arrayList2, null);
            }
            Map<String, String> map4 = this.analyticsContextMap;
            a aVar6 = this.onPaymentAddEditCreditNavigationListener;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                aVar6 = null;
            }
            String message2 = errorB2 != null ? errorB2.getMessage() : null;
            v30.c cVar9 = this.payViewModel;
            int size3 = (cVar9 == null || (listR2 = cVar9.r0()) == null) ? 0 : listR2.size();
            v30.c cVar10 = this.payViewModel;
            String strU1 = cVar10 != null ? cVar10.u0(zAreEqual, true) : null;
            g0.I(map4, aVar6, message2, size3, strU1 != null ? strU1 : "500");
            a aVar7 = this.onPaymentAddEditCreditNavigationListener;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                aVar3 = aVar7;
            }
            aVar3.d(false, processedCards, errorB2, !zAreEqual);
        }
    }

    private final void k4() {
        this.mRecognizer = new BlinkCardRecognizer();
        BlinkCardRecognizer blinkCardRecognizer = this.mRecognizer;
        yg0.c cVar = null;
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
        yg0.b bVar = new yg0.b(recognizerBundle);
        this.settings = bVar;
        bVar.y(false);
        yg0.b bVar2 = this.settings;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
            bVar2 = null;
        }
        bVar2.z(false);
        yg0.b bVar3 = this.settings;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
            bVar3 = null;
        }
        bVar3.x(pm.k.dpayMicroBlinkStyle);
        yg0.c cVar2 = this.settings;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settings");
        } else {
            cVar = cVar2;
        }
        yg0.a.a(this, 303, cVar);
    }

    private final void m4(f30.c country) {
        np.g gVar = get_binding();
        if (gVar != null) {
            String strI4 = i4(country);
            String strH4 = h4(country);
            v30.a aVar = this.viewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            f30.d[] dVarArrG0 = aVar.g0(country);
            gVar.creditStateErrorLabel.setText(strH4);
            if (dVarArrG0.length == 0) {
                gVar.creditStatePickerField.setVisibility(8);
                gVar.creditStateErrorLabel.setVisibility(4);
                gVar.creditStateField.setLabel(strI4);
                gVar.creditStateField.setErrorMessage(strH4);
                gVar.creditStateField.setVisibility(0);
                return;
            }
            gVar.creditStatePickerField.setLabel(strI4);
            gVar.creditStatePickerField.setErrorMessage(strH4);
            DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditStatePickerField;
            Intrinsics.checkNotNull(dpayHyperionPickerTextField, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField<com.disney.wdpro.payments.models.SubContent.State>");
            dpayHyperionPickerTextField.Z(dVarArrG0, strI4, requireContext());
            gVar.creditStatePickerField.setVisibility(0);
            gVar.creditStatePickerField.x();
            gVar.creditStateErrorLabel.setVisibility(4);
            gVar.creditStatePickerField.setValidationColor(androidx.core.content.a.getColor(requireContext(), pm.b.text_hint));
            gVar.creditStateField.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n4(b bVar, com.disney.wdpro.payments.models.n nVar) throws IOException {
        v30.c cVar = bVar.payViewModel;
        if (cVar == null || !cVar.getSessionLoaded()) {
            return;
        }
        v30.a aVar = bVar.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        com.disney.wdpro.payments.models.h hVarD = nVar.d();
        Intrinsics.checkNotNullExpressionValue(hVarD, "getUser(...)");
        aVar.r0(hVarD, nVar.a());
        bVar.D3();
        a aVar2 = bVar.onPaymentAddEditCreditNavigationListener;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            aVar2 = null;
        }
        aVar2.f(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o4(b bVar, Throwable th) {
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            a aVar = bVar.onPaymentAddEditCreditNavigationListener;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                aVar = null;
            }
            aVar.f(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            v30.c cVar = bVar.payViewModel;
            linkedHashMap.put("SESSION_TOKEN", cVar != null ? cVar.getSessionToken() : null);
            v30.c cVar2 = bVar.payViewModel;
            linkedHashMap.put("CLIENT_ID", cVar2 != null ? cVar2.getClientId() : null);
            ((com.disney.wdpro.commons.f) bVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p4(b bVar, com.disney.wdpro.payments.models.m mVar) {
        bVar.j4(mVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q4(b bVar, View view, com.disney.wdpro.payments.models.n nVar) {
        v30.c cVar = bVar.payViewModel;
        if (cVar == null || !cVar.getSessionLoaded()) {
            return;
        }
        z4(bVar, view, false, 2, null);
    }

    private final void r4() {
        String strD;
        v30.a aVar = this.viewModel;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        if (!aVar.getCardOnFile()) {
            v30.c cVar = this.payViewModel;
            if (cVar != null) {
                v30.a aVar3 = this.viewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar3 = null;
                }
                String strO = aVar3.U().o();
                Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
                cVar.m1(strO);
            }
            a aVar4 = this.onPaymentAddEditCreditNavigationListener;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                aVar4 = null;
            }
            v30.a aVar5 = this.viewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar5;
            }
            aVar4.m1(aVar2.t0());
            return;
        }
        t30.e eVar = t30.e.INSTANCE;
        if (!eVar.F()) {
            v30.c cVar2 = this.payViewModel;
            if (cVar2 != null) {
                v30.a aVar6 = this.viewModel;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar6 = null;
                }
                String strO2 = aVar6.U().o();
                Intrinsics.checkNotNullExpressionValue(strO2, "getCardToken(...)");
                cVar2.f1(strO2);
            }
            v30.c cVar3 = this.payViewModel;
            if (cVar3 != null) {
                v30.a aVar7 = this.viewModel;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar7 = null;
                }
                String strO3 = aVar7.U().o();
                Intrinsics.checkNotNullExpressionValue(strO3, "getCardToken(...)");
                cVar3.m1(strO3);
            }
            a aVar8 = this.onPaymentAddEditCreditNavigationListener;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                aVar8 = null;
            }
            v30.a aVar9 = this.viewModel;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar9;
            }
            aVar8.m1(aVar2.t0());
            return;
        }
        t30.p pVar = this.deleteConfirmationAlertDialog;
        if (pVar != null) {
            String strT = eVar.t();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            v30.a aVar10 = this.viewModel;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar10 = null;
            }
            if (((g30.b) aVar10.T().getValue()) != null) {
                eVar.p();
            }
            objectRef.element = null;
            if (strT != null) {
                v30.a aVar11 = this.viewModel;
                if (aVar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar11 = null;
                }
                String strN = aVar11.U().n();
                Intrinsics.checkNotNull(strN);
                String strReplaceFirst$default = StringsKt.replaceFirst$default(strT, "{{arg}}", strN, false, 4, (Object) null);
                v30.a aVar12 = this.viewModel;
                if (aVar12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar12 = null;
                }
                String strM = aVar12.U().m();
                Intrinsics.checkNotNullExpressionValue(strM, "getCardDisplayNumber(...)");
                strD = StringsKt.replaceFirst$default(strReplaceFirst$default, "{{arg}}", StringsKt.replace$default(strM, "*", "", false, 4, (Object) null), false, 4, (Object) null);
            } else {
                strD = null;
            }
            String strU = eVar.u();
            if (strU == null) {
                androidx.fragment.app.r rVarRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                strU = f0.d(rVarRequireActivity, "payment_delete_sv_alert_title");
            }
            pVar.p(strU);
            if (strD == null) {
                androidx.fragment.app.r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                strD = f0.d(rVarRequireActivity2, "payment_delete_sv_alert_message");
            }
            pVar.n(strD);
            pVar.l(new Function0() { // from class: p30.k1
                public final Object invoke() {
                    return com.disney.wdpro.paymentsui.fragments.b.s4(this.a);
                }
            });
            t30.p.f(pVar, false, 1, null);
            pVar.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s4(b bVar) {
        v30.c cVar = bVar.payViewModel;
        v30.a aVar = null;
        if (cVar != null) {
            v30.a aVar2 = bVar.viewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar2 = null;
            }
            String strO = aVar2.U().o();
            Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
            cVar.f1(strO);
        }
        v30.c cVar2 = bVar.payViewModel;
        if (cVar2 != null) {
            v30.a aVar3 = bVar.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            String strO2 = aVar3.U().o();
            Intrinsics.checkNotNullExpressionValue(strO2, "getCardToken(...)");
            cVar2.m1(strO2);
        }
        a aVar4 = bVar.onPaymentAddEditCreditNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            aVar4 = null;
        }
        v30.a aVar5 = bVar.viewModel;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar = aVar5;
        }
        aVar4.m1(aVar.t0());
        return Unit.INSTANCE;
    }

    private final void t4() {
        if (get_binding() != null) {
            t30.e.INSTANCE.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v4(b bVar, View view) {
        bVar.r4();
    }

    private final void w4(com.disney.wdpro.payments.models.a address) {
        f30.c cVar;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        np.g gVar = get_binding();
        if (gVar != null) {
            String strA = address.a();
            f30.d dVar = null;
            if (strA != null && (!StringsKt.isBlank(strA))) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.creditAddressLineOneField;
                if (dpayHyperionContentAwareTextField2 != null) {
                    dpayHyperionContentAwareTextField2.setText(address.a());
                }
                EditText editText = gVar.creditAddressLineOneField.getEditText();
                String strA2 = address.a();
                editText.setContentDescription(strA2 != null ? new Regex("[0-9](?!$)").replace(strA2, "$0 ") : null);
            }
            String strB = address.b();
            if (strB != null && (!StringsKt.isBlank(strB))) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.creditAddressLineTwoField;
                if (dpayHyperionContentAwareTextField3 != null) {
                    dpayHyperionContentAwareTextField3.setText(address.b());
                }
                EditText editText2 = gVar.creditAddressLineTwoField.getEditText();
                String strB2 = address.b();
                editText2.setContentDescription(strB2 != null ? new Regex("[0-9](?!$)").replace(strB2, "$0 ") : null);
            }
            String strC = address.c();
            if (strC != null && (!StringsKt.isBlank(strC)) && (dpayHyperionContentAwareTextField = gVar.creditCityField) != null) {
                dpayHyperionContentAwareTextField.setText(address.c());
            }
            String strE = address.e();
            if (strE != null && (!StringsKt.isBlank(strE))) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.creditPostalCodeField;
                if (dpayHyperionContentAwareTextField4 != null) {
                    dpayHyperionContentAwareTextField4.setText(address.e());
                }
                EditText editText3 = gVar.creditPostalCodeField.getEditText();
                String strE2 = address.e();
                editText3.setContentDescription(strE2 != null ? new Regex("[0-9](?!$)").replace(strE2, "$0 ") : null);
            }
            v30.a aVar = this.viewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            f30.c[] cVarArrO = aVar.O();
            if (cVarArrO == null) {
                cVar = null;
                break;
            }
            int length = cVarArrO.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    cVar = null;
                    break;
                }
                cVar = cVarArrO[i2];
                if (Intrinsics.areEqual(cVar.getName(), address.d()) || Intrinsics.areEqual(cVar.a(), address.d())) {
                    break;
                } else {
                    i2++;
                }
            }
            if (cVar != null) {
                gVar.creditCountryPickerField.setSelectedEntry(cVar);
                m4(cVar);
            }
            if (gVar.creditStateField.getVisibility() == 0) {
                gVar.creditStateField.setText(address.f());
                return;
            }
            if (cVar != null) {
                DpayHyperionPickerTextField dpayHyperionPickerTextField = gVar.creditStatePickerField;
                v30.a aVar2 = this.viewModel;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar2 = null;
                }
                for (f30.d dVar2 : aVar2.g0(cVar)) {
                    if (Intrinsics.areEqual(dVar2.getName(), address.f()) || Intrinsics.areEqual(dVar2.a(), address.f())) {
                        dVar = dVar2;
                        break;
                    }
                }
                dpayHyperionPickerTextField.setSelectedEntry(dVar);
            }
        }
    }

    private final void x3(DisplayCard card) {
        a aVar = this.onPaymentAddEditCreditNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            aVar = null;
        }
        aVar.U(card);
    }

    private final void x4() {
        ImageView imageView;
        np.g gVar = get_binding();
        if (gVar == null) {
            return;
        }
        t30.e eVar = t30.e.INSTANCE;
        if (!eVar.o().d()) {
            ImageView imageView2 = gVar.disVisaCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView2, "disVisaCardIconView");
            d0.a(imageView2, eVar.m("m").get("dvis"));
            ImageView imageView3 = gVar.visaCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView3, "visaCardIconView");
            d0.a(imageView3, eVar.m("m").get("vis"));
            ImageView imageView4 = gVar.amxCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView4, "amxCardIconView");
            d0.a(imageView4, eVar.m("m").get("amx"));
            ImageView imageView5 = gVar.masCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView5, "masCardIconView");
            d0.a(imageView5, eVar.m("m").get("mas"));
            ImageView imageView6 = gVar.discoverCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView6, "discoverCardIconView");
            d0.a(imageView6, eVar.m("m").get("dnn"));
            ImageView imageView7 = gVar.dinersCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView7, "dinersCardIconView");
            d0.a(imageView7, eVar.m("m").get("din"));
            ImageView imageView8 = gVar.jpCtyBnkCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView8, "jpCtyBnkCardIconView");
            d0.a(imageView8, eVar.m("m").get("jcb"));
            ImageView imageView9 = gVar.chnaUnPyCardIconView;
            Intrinsics.checkNotNullExpressionValue(imageView9, "chnaUnPyCardIconView");
            d0.a(imageView9, eVar.m("m").get("cup"));
            gVar.disVisaCardIconView.setContentDescription(f0.f(this, "payment_disney_visa_card"));
            gVar.visaCardIconView.setContentDescription(f0.f(this, "payment_visa_card"));
            gVar.amxCardIconView.setContentDescription(f0.f(this, "payment_amex_card"));
            gVar.masCardIconView.setContentDescription(f0.f(this, "payment_mastercard_card"));
            gVar.discoverCardIconView.setContentDescription(f0.f(this, "payment_discover_card"));
            gVar.dinersCardIconView.setContentDescription(f0.f(this, "payment_diners_card"));
            gVar.jpCtyBnkCardIconView.setContentDescription(f0.f(this, "payment_jcb_card"));
            gVar.chnaUnPyCardIconView.setContentDescription(f0.f(this, "payment_unionpay_card"));
            return;
        }
        LinearLayout linearLayout = gVar.cardLogoLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "cardLogoLayout");
        List<String> listA = eVar.o().a();
        int childCount = linearLayout.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 < listA.size()) {
                View childAt = linearLayout.getChildAt(i2);
                imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                if (imageView != null) {
                    d0.a(imageView, t30.e.INSTANCE.m("m").get(listA.get(i2)));
                }
            } else {
                View childAt2 = linearLayout.getChildAt(i2);
                ImageView imageView10 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                if (imageView10 != null) {
                    d0.a(imageView10, t30.e.INSTANCE.m("m").get(listA.get(0)));
                }
                View childAt3 = linearLayout.getChildAt(i2);
                imageView = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
            }
            if (i2 == childCount) {
                return;
            } else {
                i2++;
            }
        }
    }

    private final void y3(np.g b) {
        b.cardMergeErrorLabel.setText(f0.f(this, "payment_wallet_merge_error"));
        b.requiredHint.setText(f0.f(this, "payment_required_hint"));
        b.creditCardNumberErrorLabel.setText(f0.f(this, "payment_credit_card_num_error"));
        b.expDateErrorLabel.setText(f0.f(this, "payment_exp_date_error"));
        b.creditSecurityCodeErrorLabel.setText(f0.f(this, "payment_card_sec_error"));
        b.cardHolderNameErrorLabel.setText(f0.f(this, "payment_cardholder_error"));
        b.creditAddressSectionLabel.setText(f0.f(this, "payment_billing_address"));
        b.creditCountryErrorLabel.setText(f0.f(this, "payment_country"));
        b.creditAddressLineOneErrorLabel.setText(f0.f(this, "payment_addr_line_one_error"));
        b.creditAddressLineTwoErrorLabel.setText(f0.f(this, "payment_addr_line_error"));
        b.creditCityErrorLabel.setText(f0.f(this, "payment_city_error"));
        b.creditStateErrorLabel.setText(f0.f(this, "payment_state_error"));
        b.creditPostalCodeErrorLabel.setText(f0.f(this, "payment_zip_code_error"));
        b.creditPhoneNumberErrorLabel.setText(f0.f(this, "payment_phone_num_error"));
        b.creditSaveCardToProfile.setText(f0.f(this, "payment_save_to_profile"));
        b.creditSaveCardToProfileHint.setText(f0.f(this, "payment_save_card_info"));
        b.walletLimitPrompt.setText(f0.f(this, "payment_wallet_limit_error"));
        b.creditSavePaymentCard.setText(f0.f(this, "payment_continue_button"));
        b.removeCardButton.setText(f0.f(this, "payment_remove_card_label"));
        b.walletDeletePrompt.setText(f0.f(this, "payment_item_wallet_card_removable_warning_message"));
        b.creditCardNumberField.setLabel(f0.f(this, "payment_card_num_label"));
        b.expDateField.setLabel(f0.f(this, "payment_exp_date_label"));
        b.creditSecurityCodeField.setLabel(f0.f(this, "payment_cvv_label"));
        b.cardHolderNameField.setLabel(f0.f(this, "payment_cardholder_label"));
        b.creditCountryPickerField.setLabel(f0.f(this, "payment_country_label"));
        b.creditAddressLineOneField.setLabel(f0.f(this, "payment_addr_line_one_label"));
        b.creditAddressLineTwoField.setLabel(f0.f(this, "payment_addr_line_two_label"));
        b.creditCityField.setLabel(f0.f(this, "payment_city_label"));
        b.creditStateField.setLabel(f0.f(this, "payment_territory"));
        b.creditStatePickerField.setLabel(f0.f(this, "payment_state_label"));
        b.creditPostalCodeField.setLabel(f0.f(this, "payment_zip_code_label"));
        b.creditPhoneNumberField.setLabel(f0.f(this, "payment_phone_num_label"));
        b.disVisaCardIconView.setContentDescription(f0.f(this, "payment_disney_visa_card"));
        b.visaCardIconView.setContentDescription(f0.f(this, "payment_visa_card"));
        b.masCardIconView.setContentDescription(f0.f(this, "payment_master_card"));
        b.discoverCardIconView.setContentDescription(f0.f(this, "payment_discover_card"));
        b.amxCardIconView.setContentDescription(f0.f(this, "payment_amex_card"));
        b.dinersCardIconView.setContentDescription(f0.f(this, "payment_diners_club_card"));
        b.jpCtyBnkCardIconView.setContentDescription(f0.f(this, "payment_jcb_card"));
        b.chnaUnPyCardIconView.setContentDescription(f0.f(this, "payment_credit_china_union_pay"));
    }

    /* JADX WARN: Code duplicated, block: B:119:0x023a  */
    /* JADX WARN: Code duplicated, block: B:207:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x010f A[EDGE_INSN: B:208:0x010f->B:74:0x010f BREAK  A[LOOP:1: B:68:0x00f6->B:72:0x010b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x010b A[LOOP:1: B:68:0x00f6->B:72:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x010e A[EDGE_INSN: B:73:0x010e->B:74:0x010f BREAK  A[LOOP:1: B:68:0x00f6->B:72:0x010b]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0111  */
    private final void y4(View view, boolean loadingFomCamera) {
        v30.a aVar;
        f30.c[] cVarArrO;
        f30.c cVar;
        int length;
        int i2;
        int i3;
        String strB;
        String strC;
        String strA;
        v30.c cVar2;
        f30.c cVar3;
        int i4;
        final np.g gVar = get_binding();
        if (gVar != null) {
            v30.a aVar2 = null;
            if (!loadingFomCamera) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditSecurityCodeField;
                v30.a aVar3 = this.viewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar3 = null;
                }
                if (aVar3.getShowSecurityCode()) {
                    v30.a aVar4 = this.viewModel;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar4 = null;
                    }
                    aVar4.G();
                    DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.creditSecurityCodeField;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "creditSecurityCodeField");
                    C3(dpayHyperionContentAwareTextField2);
                    gVar.creditSecurityCodeField.x();
                    i4 = 0;
                } else {
                    v30.a aVar5 = this.viewModel;
                    if (aVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar5 = null;
                    }
                    aVar5.G();
                    i4 = 8;
                }
                dpayHyperionContentAwareTextField.setVisibility(i4);
            }
            v30.a aVar6 = this.viewModel;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar6 = null;
            }
            String strA0 = aVar6.a0();
            if (strA0 != null) {
                if (!StringsKt.isBlank(strA0)) {
                    gVar.creditSecurityCodeField.setText(strA0);
                }
                Unit unit = Unit.INSTANCE;
            }
            v30.a aVar7 = this.viewModel;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar7 = null;
            }
            String strS = aVar7.S();
            if (strS != null) {
                gVar.expDateField.setText(t30.e.INSTANCE.c(strS));
                B3();
                Unit unit2 = Unit.INSTANCE;
            }
            v30.a aVar8 = this.viewModel;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar8 = null;
            }
            String strK = aVar8.K();
            if (strK != null) {
                gVar.cardHolderNameField.setText(strK);
                Unit unit3 = Unit.INSTANCE;
            }
            v30.a aVar9 = this.viewModel;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar9 = null;
            }
            com.disney.wdpro.payments.models.a aVarJ = aVar9.J();
            if (aVarJ != null) {
                String strD = aVarJ.d();
                Intrinsics.checkNotNullExpressionValue(strD, "getCountry(...)");
                if (StringsKt.isBlank(strD)) {
                    aVar = this.viewModel;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar = null;
                    }
                    cVarArrO = aVar.O();
                    if (cVarArrO != null) {
                        cVar = null;
                        break;
                    }
                    length = cVarArrO.length;
                    i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            cVar = null;
                            break;
                        }
                        cVar = cVarArrO[i2];
                        if (Intrinsics.areEqual(cVar.a(), Locale.US.getCountry())) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (cVar != null) {
                        gVar.creditCountryPickerField.setSelectedEntry(cVar);
                        z3(cVar);
                        Unit unit4 = Unit.INSTANCE;
                    }
                } else {
                    v30.a aVar10 = this.viewModel;
                    if (aVar10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar10 = null;
                    }
                    f30.c[] cVarArrO2 = aVar10.O();
                    if (cVarArrO2 == null) {
                        cVar3 = null;
                        break;
                    }
                    int length2 = cVarArrO2.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length2) {
                            cVar3 = null;
                            break;
                        }
                        cVar3 = cVarArrO2[i5];
                        if (Intrinsics.areEqual(cVar3.a(), aVarJ.d())) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (cVar3 != null) {
                        z3(cVar3);
                        w4(aVarJ);
                        Unit unit5 = Unit.INSTANCE;
                    }
                }
            } else {
                aVar = this.viewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar = null;
                }
                cVarArrO = aVar.O();
                if (cVarArrO != null) {
                    cVar = null;
                    break;
                }
                length = cVarArrO.length;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        cVar = null;
                        break;
                    }
                    cVar = cVarArrO[i2];
                    if (Intrinsics.areEqual(cVar.a(), Locale.US.getCountry())) {
                        break;
                        break;
                    }
                    i2++;
                }
                if (cVar != null) {
                    gVar.creditCountryPickerField.setSelectedEntry(cVar);
                    z3(cVar);
                    Unit unit6 = Unit.INSTANCE;
                }
            }
            v30.a aVar11 = this.viewModel;
            if (aVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar11 = null;
            }
            String strM = aVar11.M();
            if (strM == null || StringsKt.isBlank(strM)) {
                gVar.creditCountryCodePicker.setSelectedCountryByCountryCode(Locale.US.getCountry());
            } else {
                DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = gVar.creditCountryCodePicker;
                v30.a aVar12 = this.viewModel;
                if (aVar12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar12 = null;
                }
                String strM2 = aVar12.M();
                dpayHyperionInternationalPhoneNumberPicker.setSelectedCountryByDialCode(strM2 != null ? StringsKt.replace$default(strM2, "+", "", false, 4, (Object) null) : null);
            }
            v30.a aVar13 = this.viewModel;
            if (aVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar13 = null;
            }
            String strX = aVar13.X();
            if (strX != null) {
                DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.creditPhoneNumberField;
                v30.a aVar14 = this.viewModel;
                if (aVar14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar14 = null;
                }
                dpayHyperionContentAwareTextField3.setText(PhoneNumberUtils.formatNumber(strX, aVar14.getPhoneCountry()));
                EditText editText = gVar.creditPhoneNumberField.getEditText();
                String text = gVar.creditPhoneNumberField.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                editText.setContentDescription(new Regex("[0-9](?!$)").replace(text, "$0 "));
                Unit unit7 = Unit.INSTANCE;
            }
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.creditCardNumberField;
            if (dpayHyperionContentAwareTextField4 != null) {
                dpayHyperionContentAwareTextField4.h(new View.OnFocusChangeListener() { // from class: p30.b1
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        com.disney.wdpro.paymentsui.fragments.b.c5(gVar, this, view2, z);
                    }
                });
                Unit unit8 = Unit.INSTANCE;
            }
            gVar.creditSecurityCodeField.h(new View.OnFocusChangeListener() { // from class: p30.p
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.d5(this.a, gVar, view2, z);
                }
            });
            gVar.creditSecurityCodeField.h(new View.OnFocusChangeListener() { // from class: p30.b0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.A4(gVar, view2, z);
                }
            });
            gVar.cardHolderNameField.h(new View.OnFocusChangeListener() { // from class: p30.c0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.B4(this.a, gVar, view2, z);
                }
            });
            gVar.creditCountryPickerField.h(new View.OnFocusChangeListener() { // from class: p30.d0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.C4(this.a, gVar, view2, z);
                }
            });
            gVar.expDateField.h(new View.OnFocusChangeListener() { // from class: p30.e0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.D4(gVar, this, view2, z);
                }
            });
            DpayHyperionCheckBox dpayHyperionCheckBox = gVar.creditSaveCardToProfile;
            v30.a aVar15 = this.viewModel;
            if (aVar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar15 = null;
            }
            if (aVar15.getShowSaveCardOption()) {
                v30.a aVar16 = this.viewModel;
                if (aVar16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar16 = null;
                }
                if (aVar16.getEditMode() && t30.e.INSTANCE.x().u()) {
                    gVar.creditSaveCardToProfileHint.setPadding(getResources().getDimensionPixelOffset(pm.c.zero_dimen), getResources().getDimensionPixelOffset(pm.c.margin_xxlarge), gVar.creditSaveCardToProfileHint.getPaddingRight(), gVar.creditSaveCardToProfileHint.getPaddingBottom());
                    gVar.creditSaveCardToProfileHint.setVisibility(8);
                    gVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
                    i3 = 8;
                } else {
                    gVar.creditSaveCardToProfileHint.setPadding(getResources().getDimensionPixelOffset(pm.c.margin_xxxlarge), gVar.creditSaveCardToProfileHint.getPaddingTop(), gVar.creditSaveCardToProfileHint.getPaddingRight(), gVar.creditSaveCardToProfileHint.getPaddingBottom());
                    gVar.creditSaveCardToProfileHint.setVisibility(0);
                    gVar.creditSaveCardToProfileDisclaimer.setVisibility(0);
                    i3 = 0;
                }
            } else {
                gVar.creditSaveCardToProfileHint.setPadding(getResources().getDimensionPixelOffset(pm.c.zero_dimen), getResources().getDimensionPixelOffset(pm.c.margin_xxlarge), gVar.creditSaveCardToProfileHint.getPaddingRight(), gVar.creditSaveCardToProfileHint.getPaddingBottom());
                gVar.creditSaveCardToProfileHint.setVisibility(8);
                gVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
                i3 = 8;
            }
            dpayHyperionCheckBox.setVisibility(i3);
            DpayHyperionCheckBox dpayHyperionCheckBox2 = gVar.creditSaveCardToProfile;
            v30.a aVar17 = this.viewModel;
            if (aVar17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar17 = null;
            }
            if (aVar17.getReplacingCardOnFile()) {
                strB = t30.e.INSTANCE.B();
                if (strB == null) {
                    strB = f0.f(this, "payment_replace_card");
                }
            } else {
                strB = t30.e.INSTANCE.B();
                if (strB == null) {
                    strB = f0.f(this, "payment_save_to_profile");
                }
            }
            dpayHyperionCheckBox2.setText(strB);
            TextView textView = gVar.creditSaveCardToProfileHint;
            v30.a aVar18 = this.viewModel;
            if (aVar18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar18 = null;
            }
            CharSequence charSequenceFromHtml = "";
            if (aVar18.getEditMode() && t30.e.INSTANCE.x().u()) {
                strC = "";
            } else if (gVar.creditSaveCardToProfile.getVisibility() == 0) {
                strC = t30.e.INSTANCE.C();
                if (strC == null) {
                    strC = f0.f(this, "payment_save_card_info");
                }
            } else {
                strC = t30.e.INSTANCE.C();
                if (strC == null) {
                    strC = f0.f(this, "payment_save_card_info");
                }
            }
            textView.setText(strC);
            TextView textView2 = gVar.creditSaveCardToProfileDisclaimer;
            v30.a aVar19 = this.viewModel;
            if (aVar19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar19 = null;
            }
            if ((aVar19.getEditMode() && t30.e.INSTANCE.x().u()) || (gVar.creditSaveCardToProfile.getVisibility() != 0 ? (strA = t30.e.INSTANCE.A()) == null : (strA = t30.e.INSTANCE.A()) == null)) {
                strA = "";
            }
            textView2.setText(strA);
            t30.e eVar = t30.e.INSTANCE;
            String strD2 = eVar.D();
            if (strD2 != null) {
                TextView textView3 = gVar.creditSaveCardToProfileTnC;
                v30.a aVar20 = this.viewModel;
                if (aVar20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar20 = null;
                }
                if (!aVar20.getEditMode() || !eVar.x().u()) {
                    charSequenceFromHtml = gVar.creditSaveCardToProfile.getVisibility() == 0 ? Html.fromHtml(strD2, 0) : Html.fromHtml(strD2, 0);
                }
                textView3.setText(charSequenceFromHtml);
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
                textView3.setVisibility(0);
            }
            DpayHyperionCheckBox dpayHyperionCheckBox3 = gVar.creditSaveCardToProfile;
            v30.a aVar21 = this.viewModel;
            if (aVar21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar21 = null;
            }
            dpayHyperionCheckBox3.setChecked(aVar21.o0());
            gVar.creditSaveCardToProfile.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p30.g0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.E4(this.a, compoundButton, z);
                }
            });
            if (eVar.x().u() && eVar.x().b() == 0) {
                gVar.saveToProfileLayout.setVisibility(8);
            } else if (eVar.x().u() && (cVar2 = this.payViewModel) != null && t30.d.d(cVar2)) {
                gVar.walletLimitPrompt.setVisibility(0);
                LinearLayout linearLayout = gVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "saveToProfileLayout");
                t30.u.e(linearLayout, false, false, 2, null);
                gVar.creditSaveCardToProfileDisclaimer.setVisibility(8);
                gVar.creditSaveCardToProfileHint.setVisibility(8);
            } else {
                LinearLayout linearLayout2 = gVar.saveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "saveToProfileLayout");
                t30.u.e(linearLayout2, true, false, 2, null);
                gVar.walletLimitPrompt.setVisibility(8);
            }
            EditText editText2 = gVar.cardHolderNameField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            w.a(editText2, new Function1() { // from class: p30.h0
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.F4(this.a, (String) obj);
                }
            });
            EditText editText3 = gVar.creditSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText3, "getEditText(...)");
            w.a(editText3, new Function1() { // from class: p30.i0
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.G4(this.a, (String) obj);
                }
            });
            EditText editText4 = gVar.expDateField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText4, "getEditText(...)");
            w.a(editText4, new Function1() { // from class: p30.j0
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.H4(this.a, gVar, (String) obj);
                }
            });
            gVar.expDateField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: p30.l1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i6, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.b.I4(this.a, view2, i6, keyEvent);
                }
            });
            gVar.creditAddressLineOneField.h(new View.OnFocusChangeListener() { // from class: p30.m1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.J4(this.a, gVar, view2, z);
                }
            });
            gVar.creditAddressLineTwoField.h(new View.OnFocusChangeListener() { // from class: p30.n1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.K4(gVar, view2, z);
                }
            });
            gVar.creditCityField.h(new View.OnFocusChangeListener() { // from class: p30.o1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.L4(this.a, gVar, view2, z);
                }
            });
            gVar.creditStateField.h(new View.OnFocusChangeListener() { // from class: p30.p1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.M4(this.a, gVar, view2, z);
                }
            });
            gVar.creditStatePickerField.h(new View.OnFocusChangeListener() { // from class: p30.k
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.N4(this.a, gVar, view2, z);
                }
            });
            gVar.creditPostalCodeField.h(new View.OnFocusChangeListener() { // from class: p30.l
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.O4(this.a, gVar, view2, z);
                }
            });
            gVar.creditPhoneNumberField.h(new View.OnFocusChangeListener() { // from class: p30.m
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.b.P4(this.a, gVar, view2, z);
                }
            });
            EditText editText5 = gVar.creditAddressLineOneField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText5, "getEditText(...)");
            w.a(editText5, new Function1() { // from class: p30.n
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.Q4(gVar, this, (String) obj);
                }
            });
            EditText editText6 = gVar.creditAddressLineTwoField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText6, "getEditText(...)");
            w.a(editText6, new Function1() { // from class: p30.o
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.R4(this.a, (String) obj);
                }
            });
            EditText editText7 = gVar.creditCityField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText7, "getEditText(...)");
            w.a(editText7, new Function1() { // from class: p30.q
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.S4(this.a, (String) obj);
                }
            });
            EditText editText8 = gVar.creditStateField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText8, "getEditText(...)");
            w.a(editText8, new Function1() { // from class: p30.r
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.T4(this.a, (String) obj);
                }
            });
            EditText editText9 = gVar.creditPostalCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText9, "getEditText(...)");
            w.a(editText9, new Function1() { // from class: p30.s
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.U4(gVar, this, (String) obj);
                }
            });
            gVar.creditStatePickerField.V(new DpayHyperionPickerTextField.e() { // from class: p30.t
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.e
                public final void a(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.V4(gVar, this, obj);
                }
            });
            gVar.creditCountryPickerField.V(new DpayHyperionPickerTextField.e() { // from class: p30.v
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.e
                public final void a(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.W4(this.a, gVar, obj);
                }
            });
            EditText editText10 = gVar.creditPhoneNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText10, "getEditText(...)");
            w.a(editText10, new Function1() { // from class: p30.w
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.X4(gVar, this, (String) obj);
                }
            });
            gVar.creditCountryCodePicker.U(new DpayHyperionInternationalPhoneNumberPicker.d() { // from class: p30.x
                @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.d
                public final void a(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.Y4(gVar, this, obj);
                }
            });
            gVar.creditCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.y
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i6, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.b.Z4(gVar, textView4, i6, keyEvent);
                }
            });
            gVar.expDateField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.z
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i6, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.b.a5(gVar, textView4, i6, keyEvent);
                }
            });
            gVar.creditPostalCodeField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.a0
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView4, int i6, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.b.b5(gVar, textView4, i6, keyEvent);
                }
            });
            v30.a aVar22 = this.viewModel;
            if (aVar22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar22;
            }
            String strS2 = aVar2.S();
            if (strS2 != null) {
                gVar.expDateField.setText(eVar.c(strS2));
                Unit unit9 = Unit.INSTANCE;
            }
            x4();
            t4();
            gVar.creditCardUsage.requestFocus();
            if (eVar.L()) {
                eVar.l0(false);
                TextView textView4 = gVar.cardMergeErrorLabel;
                eVar.p();
                textView4.setText(f0.f(this, "payment_reload_wallet_card_label"));
                textView4.setVisibility(0);
            }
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
    private final void z3(f30.c country) {
        np.g gVar = get_binding();
        if (gVar != null) {
            t30.e.INSTANCE.g0(country);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = gVar.creditAddressLineOneField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField, "creditAddressLineOneField");
            C3(dpayHyperionContentAwareTextField);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = gVar.creditAddressLineTwoField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField2, "creditAddressLineTwoField");
            C3(dpayHyperionContentAwareTextField2);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField3 = gVar.creditCityField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField3, "creditCityField");
            C3(dpayHyperionContentAwareTextField3);
            gVar.creditCityErrorLabel.setVisibility(4);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField4 = gVar.creditStateField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField4, "creditStateField");
            C3(dpayHyperionContentAwareTextField4);
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField5 = gVar.creditPostalCodeField;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionContentAwareTextField5, "creditPostalCodeField");
            C3(dpayHyperionContentAwareTextField5);
            gVar.creditStatePickerField.setEmptyAllowed(true);
            gVar.creditStatePickerField.r();
            gVar.creditStatePickerField.setEmptyAllowed(false);
            gVar.creditPostalCodeField.getEditText().removeTextChangedListener(this.canadaPostalCodeFormatter);
            gVar.creditPostalCodeField.p();
            String strA = country.a();
            if (Intrinsics.areEqual(strA, Locale.US.getCountry())) {
                gVar.creditPostalCodeField.setLabel(f0.f(this, "payment_zip_code_label"));
                gVar.creditPostalCodeField.g(new InputFilter.LengthFilter(5));
                gVar.creditPostalCodeField.getEditText().setInputType(2);
                gVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_zip_code_empty_error"));
            } else if (Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
                gVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label"));
                gVar.creditPostalCodeField.getEditText().setInputType(1);
                gVar.creditPostalCodeField.g(new InputFilter.LengthFilter(8));
                gVar.creditPostalCodeField.g(new InputFilter.AllCaps());
                gVar.creditPostalCodeField.g(this.zipCodeFilter);
                gVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_postal_code_empty_error"));
                gVar.creditPostalCodeField.getEditText().addTextChangedListener(this.canadaPostalCodeFormatter);
            } else if (Intrinsics.areEqual(strA, Locale.UK.getCountry())) {
                gVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label"));
                gVar.creditPostalCodeField.getEditText().setInputType(1);
                gVar.creditPostalCodeField.g(new InputFilter.LengthFilter(8));
                gVar.creditPostalCodeField.g(new InputFilter.AllCaps());
                gVar.creditPostalCodeField.g(this.zipCodeFilter);
                gVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_postal_code_empty_error"));
            } else {
                gVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label"));
                gVar.creditPostalCodeField.g(new InputFilter.LengthFilter(10));
                gVar.creditPostalCodeField.g(this.zipCodeFilter);
                gVar.creditPostalCodeField.getEditText().setInputType(1);
                gVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_postal_code_empty_error"));
            }
            m4(country);
        }
    }

    static /* synthetic */ void z4(b bVar, View view, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        bVar.y4(view, z);
    }

    public final v30.d g4() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void l4(DisplayCard displayCard, androidx.fragment.app.r activity) throws IOException {
        this.inLineView = true;
        v30.a aVar = null;
        if (activity != null) {
            this.viewModel = (v30.a) v1.d(activity, getViewModelFactory()).a(v30.a.class);
            g4();
            this.payViewModel = (v30.c) v1.d(activity, (u1.c) null).a(v30.c.class);
            v30.a aVar2 = this.viewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar2 = null;
            }
            aVar2.v0();
        }
        if (displayCard != null) {
            v30.a aVar3 = this.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            aVar3.z0(true);
        }
        com.disney.wdpro.payments.models.n nVar = this.session;
        if (nVar != null) {
            v30.a aVar4 = this.viewModel;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar = aVar4;
            }
            com.disney.wdpro.payments.models.h hVarD = nVar.d();
            Intrinsics.checkNotNullExpressionValue(hVarD, "getUser(...)");
            aVar.s0(hVarD, nVar.a(), displayCard);
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IOException {
        String string;
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField;
        EditText editText;
        Editable text;
        r0<com.disney.wdpro.payments.models.n> r0VarA0;
        com.disney.wdpro.payments.models.n nVar;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 303) {
            a aVar = null;
            v30.a aVar2 = null;
            if (resultCode != -1 || data == null) {
                Map<String, String> map = this.analyticsContextMap;
                n30.c cVar = n30.c.CancelCameraScan;
                a aVar3 = this.onPaymentAddEditCreditNavigationListener;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    aVar = aVar3;
                }
                g0.b(map, cVar, aVar);
                return;
            }
            BaseIntentTransferable baseIntentTransferable = this.mRecognizerBundle;
            if (baseIntentTransferable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizerBundle");
                baseIntentTransferable = null;
            }
            baseIntentTransferable.g(data);
            Entity entity = this.mRecognizer;
            if (entity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecognizer");
                entity = null;
            }
            BlinkCardRecognizer.Result resultD = entity.d();
            Intrinsics.checkNotNullExpressionValue(resultD, "getResult(...)");
            BlinkCardRecognizer.Result result = resultD;
            if (result.i() != Recognizer.Result.a.Valid) {
                LogInstrumentation.e("microBlink-result", "Invalid Results: " + result);
                v30.c cVar2 = this.payViewModel;
                if (cVar2 != null) {
                    t30.e.INSTANCE.b0(cVar2, result.i().name());
                    return;
                }
                return;
            }
            v30.c cVar3 = this.payViewModel;
            if (cVar3 != null) {
                t30.e.INSTANCE.c0(cVar3, result);
            }
            String strB = result.n().b();
            Intrinsics.checkNotNullExpressionValue(strB, "getOriginalDateString(...)");
            boolean zW0 = t30.e.INSTANCE.w0(strB);
            String strP = result.p();
            if (strP == null || strP.length() == 0) {
                np.g gVar = get_binding();
                string = (gVar == null || (dpayHyperionContentAwareTextField = gVar.cardHolderNameField) == null || (editText = dpayHyperionContentAwareTextField.getEditText()) == null || (text = editText.getText()) == null) ? null : text.toString();
            } else {
                string = result.p();
            }
            com.disney.wdpro.payments.models.c.a aVarH = new com.disney.wdpro.payments.models.c.a().h(string);
            if (!zW0) {
                strB = "";
            }
            com.disney.wdpro.payments.models.c.a aVarL = aVarH.i(strB).s(result.m()).v(g30.a.CREDIT_CARD).l(true);
            Map<String, String> map2 = this.analyticsContextMap;
            n30.c cVar4 = n30.c.PaymentCardCaptured;
            a aVar4 = this.onPaymentAddEditCreditNavigationListener;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                aVar4 = null;
            }
            g0.b(map2, cVar4, aVar4);
            v30.c cVar5 = this.payViewModel;
            if (cVar5 == null || (r0VarA0 = cVar5.A0()) == null || (nVar = (com.disney.wdpro.payments.models.n) r0VarA0.getValue()) == null) {
                return;
            }
            v30.a aVar5 = this.viewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar5;
            }
            com.disney.wdpro.payments.models.h hVarD = nVar.d();
            Intrinsics.checkNotNullExpressionValue(hVarD, "getUser(...)");
            com.disney.wdpro.payments.models.e eVarA = nVar.a();
            String strL = result.l();
            Intrinsics.checkNotNullExpressionValue(strL, "getCardNumber(...)");
            String strReplace$default = StringsKt.replace$default(strL, " ", "", false, 4, (Object) null);
            com.disney.wdpro.payments.models.c cVarA = aVarL.a();
            Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
            aVar2.s0(hVarD, eVarA, new DisplayCard(strReplace$default, null, cVarA, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 0.0d, false, false, false, false, 2097136, null));
            View view = getView();
            if (view != null) {
                y4(view, true);
            }
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof a)) {
                throw new RuntimeException("Parent fragment must implement " + a.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof a)) {
                throw new RuntimeException(getContext() + " must implement " + a.class.getSimpleName());
            }
            a aVarRequireActivity = requireActivity();
            if (aVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener");
            }
            parentFragment = aVarRequireActivity;
        }
        this.onPaymentAddEditCreditNavigationListener = parentFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.viewModel == null) {
            this.viewModel = (v30.a) v1.d(requireActivity(), getViewModelFactory()).a(v30.a.class);
        }
        if (this.payViewModel != null) {
            return;
        }
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        g4();
        this.payViewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        r0<y<com.disney.wdpro.payments.models.m>> r0VarX0;
        r0<Throwable> r0VarB0;
        r0<com.disney.wdpro.payments.models.n> r0VarA0;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditCCFrag", b.class.getName());
        this._binding = np.g.c(inflater, container, false);
        np.g gVar = get_binding();
        ScrollView scrollViewB = gVar != null ? gVar.b() : null;
        if (!this.formOnly) {
            D3();
            u4();
            return scrollViewB;
        }
        v30.c cVar = this.payViewModel;
        if (cVar != null && (r0VarA0 = cVar.A0()) != null) {
            r0VarA0.observe(getViewLifecycleOwner(), new s0() { // from class: p30.u
                public final void onChanged(Object obj) throws IOException {
                    com.disney.wdpro.paymentsui.fragments.b.n4(this.a, (com.disney.wdpro.payments.models.n) obj);
                }
            });
        }
        v30.c cVar2 = this.payViewModel;
        if (cVar2 != null && (r0VarB0 = cVar2.B0()) != null) {
            r0VarB0.observe(getViewLifecycleOwner(), new s0() { // from class: p30.f0
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.b.o4(this.a, (Throwable) obj);
                }
            });
        }
        v30.c cVar3 = this.payViewModel;
        if (cVar3 != null && (r0VarX0 = cVar3.x0()) != null) {
            r0VarX0.observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.q0
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.b.p4(this.a, (com.disney.wdpro.payments.models.m) obj);
                }
            }));
        }
        return scrollViewB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(final View view, Bundle savedInstanceState) {
        r0<com.disney.wdpro.payments.models.n> r0VarA0;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        if (!this.formOnly) {
            z4(this, view, false, 2, null);
            return;
        }
        v30.c cVar = this.payViewModel;
        if (cVar == null || (r0VarA0 = cVar.A0()) == null) {
            return;
        }
        r0VarA0.observe(getViewLifecycleOwner(), new s0() { // from class: p30.j
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.b.q4(this.a, view, (com.disney.wdpro.payments.models.n) obj);
            }
        });
    }

    public final void u4() {
        np.g gVar;
        v30.a aVar = this.viewModel;
        v30.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        if (!aVar.getEditMode() || (gVar = get_binding()) == null) {
            return;
        }
        int i2 = 0;
        gVar.creditCardNumberField.setFocusable(false);
        gVar.creditCardNumberField.setEnabled(false);
        gVar.creditCardNumberField.setBackgroundResource(pm.d.dpay_hyperion_input_box_disabled);
        gVar.creditCardNumberField.getEditText().setTextColor(androidx.core.content.a.getColor(requireContext(), pm.b.hyperion_slate_900));
        gVar.creditSaveCardToProfileHint.setVisibility(8);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.deleteConfirmationAlertDialog = new t30.p(rVarRequireActivity);
        t30.e eVar = t30.e.INSTANCE;
        if (eVar.x().u()) {
            v30.a aVar3 = this.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            if (aVar3.U().v().booleanValue()) {
                TextView textView = gVar.removeCardButton;
                textView.setOnClickListener(new View.OnClickListener() { // from class: p30.i1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        com.disney.wdpro.paymentsui.fragments.b.v4(this.a, view);
                    }
                });
                textView.setVisibility(0);
                return;
            }
        }
        TextView textView2 = gVar.removeCardButton;
        TextView textView3 = gVar.walletDeletePrompt;
        v30.a aVar4 = this.viewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar2 = aVar4;
        }
        if (aVar2.U().v().booleanValue()) {
            i2 = 8;
        } else {
            eVar.p();
        }
        textView3.setVisibility(i2);
        textView2.setVisibility(8);
    }

    public b(com.disney.wdpro.payments.models.n nVar, boolean z) {
        this.session = nVar;
        this.formOnly = z;
        this.analyticsContextMap = new LinkedHashMap();
        this.nameFilter = new m();
        this.cityFilter = new c();
        this.usCanPhoneValidator = new i0();
        this.phoneValidator = new h0();
        this.canadaPostalCodeFormatter = new C0028b();
        this.zipCodeFilter = new o();
        this.phoneNumberFilter = new n();
    }

    public /* synthetic */ b(com.disney.wdpro.payments.models.n nVar, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : nVar, (i2 & 2) != 0 ? false : z);
    }
}
