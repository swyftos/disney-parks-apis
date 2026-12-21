package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.SubContent.AddressData;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.ValidationRules;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.microblink.blinkcard.MicroblinkSDK;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.RecognizerCompatibility;
import com.microblink.blinkcard.util.RecognizerCompatibilityStatus;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: CardValidator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001d\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\bJ\u0017\u0010\u001e\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\bJ\u0017\u0010\"\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\"\u0010#J!\u0010'\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010\bJ\u0015\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010\bJ\u0015\u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010\bJ\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u0010/J\u0015\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b1\u0010/J\u0015\u00102\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b2\u0010\bJ\u0017\u00102\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b5\u0010\bJ\u001d\u00108\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004¢\u0006\u0004\b8\u00109J\u0017\u00108\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b8\u0010\bJ\u001f\u0010=\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u00020\u00062\b\u0010?\u001a\u0004\u0018\u00010\u00042\b\u0010@\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bA\u00109J\u0017\u0010C\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bC\u0010\bJ\u0017\u0010D\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bD\u0010\bJ\u0015\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u0004¢\u0006\u0004\bF\u0010\bJ\u0015\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020K2\b\u0010J\u001a\u0004\u0018\u00010%¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004¢\u0006\u0004\bN\u0010IJ\u0015\u0010O\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004¢\u0006\u0004\bO\u0010IJ\u0015\u0010P\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004¢\u0006\u0004\bP\u0010IJ\u001f\u0010S\u001a\u0004\u0018\u00010\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0004¢\u0006\u0004\bS\u0010TJ!\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040U2\u0006\u0010R\u001a\u00020\u0004¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020K¢\u0006\u0004\bX\u0010YJ\u001f\u0010\\\u001a\u0004\u0018\u00010\u00042\u0006\u0010Z\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u0004¢\u0006\u0004\b\\\u0010TJ\r\u0010^\u001a\u00020]¢\u0006\u0004\b^\u0010_J\u001d\u0010d\u001a\u00020\u00062\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0019\u0010g\u001a\u00020\t*\u00020b2\u0006\u0010f\u001a\u00020\u0004¢\u0006\u0004\bg\u0010hJ\u0019\u0010k\u001a\u00020\t*\u00020b2\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJb\u0010w\u001a\u00020\t2\u0006\u0010n\u001a\u00020m2\u0006\u0010o\u001a\u00020\u00042)\u0010u\u001a%\u0012\u001b\u0012\u0019\u0012\u0006\b\u0001\u0012\u00020r0q¢\u0006\f\bs\u0012\b\b\u001b\u0012\u0004\b\b(t\u0012\u0004\u0012\u00020\t0p2\u0012\u0010v\u001a\n\u0012\u0006\b\u0001\u0012\u00020r0q\"\u00020rH\u0086@ø\u0001\u0000¢\u0006\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\"\u0010{\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010|\u001a\u0004\b}\u0010Y\"\u0004\b~\u0010\u007fR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R5\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010U8\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0014\u0010\u0094\u0001R\u001d\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001d\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010\u009f\u0001R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010µ\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010°\u0001\u001a\u0006\b¶\u0001\u0010²\u0001\"\u0006\b·\u0001\u0010´\u0001R*\u0010¹\u0001\u001a\u00030¸\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R\u0014\u0010Á\u0001\u001a\u00020\u00068F¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u0015\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010\fR\u0015\u0010Å\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010\fR\u0015\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010\fR\u0015\u0010É\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010\fR\u0015\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Ì\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/CardValidator;", "", "<init>", "()V", "", "cardNumber", "", "luhnCheckValidation", "(Ljava/lang/String;)Z", "", "waitForDeviceId", "getAuthzToken", "()Ljava/lang/String;", "getClientId", "authToken", "setAuthzToken", "(Ljava/lang/String;)V", "clientId", "setClientId", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "selectedCountry", "setCountry", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "findCountryName", "(Lcom/disney/wdpro/payments/models/Address;)Ljava/lang/String;", "name", "validateCardHolderName", "validateCardHolderNameMinLength", "validateCardHolderNameMaxLength", "validateCardHolderNameCharacters", "state", "validateState", "validateAddress", "(Lcom/disney/wdpro/payments/models/Address;)Z", "securityCode", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "validateSecurityCode", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Z", "validateGiftCardEan", "validateCreditCardNumber", "validateSvCardNumber", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "isBalanceExceeded", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "isOrderAmountExceeded", "isAppliedAmountZero", "validateIssuer", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Z", "date", "validateMonth", "month", "year", "validateExpirationDate", "(Ljava/lang/String;Ljava/lang/String;)Z", "expiryDate", "phone", "isUsOrCan", "validatePhone", "(Ljava/lang/String;Z)Z", "postalCode", "country", "validatePostalCode", "addressLine", "validateAddressLine", "validateOtherAddressLine", "city", "validateCity", "number", "addSpacesToNumber", "(Ljava/lang/String;)Ljava/lang/String;", "issuerNameEnum", "", "getCvvLength", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)I", "addSlashToDate", "addSlashToFourDigitDate", "convertToFourDigitYear", "iconName", "sizeOfIcon", "getIconImageforDvic", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getCardImages", "(Ljava/lang/String;)Ljava/util/Map;", "getMaxLengthCardholderName", "()I", "field", "violatedRule", "getErrorFromCopy", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "getCardCountLimits", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "logger", "checkMicroBlinkCompat", "(Landroid/content/Context;Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;)Z", "error", "sendMicroBlinkErrorLogs", "(Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;Ljava/lang/String;)V", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer$Result;", "result", "sendMicroBlinkLogs", "(Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer$Result;)V", "Lkotlinx/coroutines/CoroutineScope;", "lifecycleScope", "sessionToken", "Lkotlin/Function1;", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "Lkotlin/ParameterName;", "newParameters", "callBackFunction", "additionalParameters", "provideDeviceInfo", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lkotlin/jvm/functions/Function1;[Lcom/disney/wdpro/payments/models/FraudParameter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardCountLimits", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel$CardCount;", "yearLength", "I", "getYearLength", "setYearLength", "(I)V", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "contentCopyData", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "getContentCopyData", "()Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "setContentCopyData", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;)V", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "addressData", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "getAddressData", "()Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "setAddressData", "(Lcom/disney/wdpro/payments/models/SubContent/AddressData;)V", "globalData", "Ljava/util/Map;", "getGlobalData", "()Ljava/util/Map;", "setGlobalData", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "clientSettingsHelper", "Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "getClientSettingsHelper", "()Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "financialSettingsHelper", "Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "getFinancialSettingsHelper", "()Lcom/disney/wdpro/paymentsui/utils/FinancialSettingsHelper;", "Ljava/lang/String;", "", "orderTotal", "D", "getOrderTotal", "()D", "setOrderTotal", "(D)V", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "dIdHelper", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "getDIdHelper", "()Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "setDIdHelper", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;)V", "", "startTime", "J", "getStartTime", "()J", "setStartTime", "(J)V", "ttp", "getTtp", "setTtp", "Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;", "validatorRules", "Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;", "getValidatorRules", "()Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;", "setValidatorRules", "(Lcom/disney/wdpro/payments/models/SubContent/ValidationRules;)V", "getShouldShowDeleteConfirmation", "()Z", "shouldShowDeleteConfirmation", "getDeleteConfirmationTitle", "deleteConfirmationTitle", "getDeleteConfirmationMessage", "deleteConfirmationMessage", "getSaveToProfileLabel", "saveToProfileLabel", "getSaveToProfileSubLabel", "saveToProfileSubLabel", "getSaveToProfileDisclaimer", "saveToProfileDisclaimer", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class CardValidator {
    public static AddressData addressData;
    private static String authToken;
    private static PaymentViewModel.Companion cardCountLimits;
    private static String clientId;
    public static ContentCopyData contentCopyData;
    public static DpayDeviceIdHelper dIdHelper;
    public static Map<String, ? extends Object> globalData;
    private static double orderTotal;
    private static Country selectedCountry;
    private static long startTime;
    private static long ttp;
    public static final CardValidator INSTANCE = new CardValidator();
    private static int yearLength = 4;
    private static final ClientSettingsHelper clientSettingsHelper = new ClientSettingsHelper();
    private static final FinancialSettingsHelper financialSettingsHelper = new FinancialSettingsHelper();

    /* JADX INFO: compiled from: CardValidator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: CardValidator.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator", f = "CardValidator.kt", i = {0, 0, 0}, l = {447, 448}, m = "provideDeviceInfo", n = {"sessionToken", "callBackFunction", "additionalParameters"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return CardValidator.this.provideDeviceInfo(null, null, null, null, this);
        }
    }

    private CardValidator() {
    }

    public final int getYearLength() {
        return yearLength;
    }

    public final void setYearLength(int i) {
        yearLength = i;
    }

    public final ValidationRules getValidatorRules() {
        Intrinsics.throwUninitializedPropertyAccessException("validatorRules");
        return null;
    }

    public final ContentCopyData getContentCopyData() {
        Intrinsics.throwUninitializedPropertyAccessException("contentCopyData");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final AddressData getAddressData() throws UninitializedPropertyAccessException {
        Intrinsics.throwUninitializedPropertyAccessException("addressData");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final Map<String, Object> getGlobalData() throws UninitializedPropertyAccessException {
        Map<String, ? extends Object> map = globalData;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalData");
        return null;
    }

    public final ClientSettingsHelper getClientSettingsHelper() {
        return clientSettingsHelper;
    }

    public final FinancialSettingsHelper getFinancialSettingsHelper() {
        return financialSettingsHelper;
    }

    public final void setOrderTotal(double d) {
        orderTotal = d;
    }

    public final String getAuthzToken() {
        return authToken;
    }

    public final String getClientId() {
        return clientId;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final DpayDeviceIdHelper getDIdHelper() throws UninitializedPropertyAccessException {
        DpayDeviceIdHelper dpayDeviceIdHelper = dIdHelper;
        if (dpayDeviceIdHelper != null) {
            return dpayDeviceIdHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dIdHelper");
        return null;
    }

    public final void setDIdHelper(DpayDeviceIdHelper dpayDeviceIdHelper) {
        Intrinsics.checkNotNullParameter(dpayDeviceIdHelper, "<set-?>");
        dIdHelper = dpayDeviceIdHelper;
    }

    public final void setStartTime(long j) {
        startTime = j;
    }

    public final long getTtp() {
        return ttp;
    }

    public final boolean getShouldShowDeleteConfirmation() {
        Object obj = getGlobalData().get("CONFIRM_WALLET_DELETE");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final String getDeleteConfirmationTitle() {
        Object obj = getContentCopyData().getCREDIT_CARD().get("walletDeleteModalTitle");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getDeleteConfirmationMessage() {
        Object obj = getContentCopyData().getCREDIT_CARD().get("walletDeleteModalBody");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getSaveToProfileLabel() {
        Object obj = getContentCopyData().getCREDIT_CARD().get("formFieldLabels");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("storedCardCheckbox");
        }
        return null;
    }

    public final String getSaveToProfileSubLabel() {
        Object obj = getContentCopyData().getCREDIT_CARD().get("storeCardCheckboxExplanation");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getSaveToProfileDisclaimer() {
        Object obj = getContentCopyData().getCREDIT_CARD().get("storedCardTermsApp");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final void setAuthzToken(String authToken2) {
        Intrinsics.checkNotNullParameter(authToken2, "authToken");
        authToken = authToken2;
    }

    public final void setClientId(String clientId2) {
        Intrinsics.checkNotNullParameter(clientId2, "clientId");
        clientId = clientId2;
    }

    public final void setCountry(Country selectedCountry2) {
        Intrinsics.checkNotNullParameter(selectedCountry2, "selectedCountry");
        selectedCountry = selectedCountry2;
    }

    public final String findCountryName(Address address) {
        Object next;
        Country country;
        Intrinsics.checkNotNullParameter(address, "address");
        List<Country> countries = getAddressData().getCountries();
        Intrinsics.checkNotNullExpressionValue(countries, "this.addressData.countries");
        Iterator<T> it = countries.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            country = (Country) next;
            if (Intrinsics.areEqual(country.getName(), address.getCountry())) {
                break;
            }
        } while (!Intrinsics.areEqual(country.getIso2(), address.getCountry()));
        Country country2 = (Country) next;
        String name = country2 != null ? country2.getName() : null;
        if (name != null) {
            return name;
        }
        String country3 = address.getCountry();
        Intrinsics.checkNotNullExpressionValue(country3, "address.country");
        return country3;
    }

    public final boolean validateCardHolderName(String name) {
        return validateCardHolderNameMinLength(name) && validateCardHolderNameMaxLength(name) && validateCardHolderNameCharacters(name);
    }

    public final boolean validateCardHolderNameMinLength(String name) {
        String strReplace$default;
        if (name == null || name.length() == 0 || name == null || (strReplace$default = StringsKt.replace$default(name, " ", "", false, 4, (Object) null)) == null || !(!StringsKt.isBlank(strReplace$default))) {
            return false;
        }
        name.length();
        getValidatorRules();
        throw null;
    }

    public final boolean validateCardHolderNameMaxLength(String name) {
        if (name == null || name.length() == 0) {
            return false;
        }
        name.length();
        getValidatorRules();
        throw null;
    }

    public final boolean validateCardHolderNameCharacters(String name) {
        if (name == null || name.length() == 0) {
            return false;
        }
        getValidatorRules();
        throw null;
    }

    public final boolean validateState(String state) {
        if (state == null) {
            return true;
        }
        getValidatorRules();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    public final boolean validateAddress(Address address) {
        boolean z;
        String stateProvince;
        String country;
        if (address != null) {
            CardValidator cardValidator = INSTANCE;
            if (cardValidator.validateAddressLine(address.getAddressLine1()) && cardValidator.validateOtherAddressLine(address.getAddressLine2())) {
                String city = address.getCity();
                Intrinsics.checkNotNullExpressionValue(city, "it.city");
                if (!cardValidator.validateCity(city) || (country = address.getCountry()) == null || country.length() == 0 || !cardValidator.validatePostalCode(address.getPostalCode(), address.getCountry())) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(address.getCountry(), Locale.US.getCountry()) && !Intrinsics.areEqual(address.getCountry(), Locale.CANADA.getCountry())) {
                return z && cardValidator.validateState(address.getStateProvince());
            }
            if (z && (stateProvince = address.getStateProvince()) != null && stateProvince.length() != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean validateSecurityCode(String securityCode, IssuerNameEnum issuer) {
        if (securityCode != null) {
            if (issuer == null) {
                return new Regex("^[0-9]{3,4}$").matches(securityCode);
            }
            if (WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()] == 1) {
                return securityCode.length() == 4;
            }
            if (securityCode.length() == 3) {
                return true;
            }
        }
        return false;
    }

    public final boolean validateGiftCardEan(String securityCode) {
        IntRange intRange = new IntRange(4, 8);
        Integer numValueOf = securityCode != null ? Integer.valueOf(securityCode.length()) : null;
        return numValueOf != null && intRange.contains(numValueOf.intValue());
    }

    public final boolean validateCreditCardNumber(String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new Regex("^[0-9]{14,16}$").matches(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null)) && luhnCheckValidation(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null));
    }

    public final boolean validateSvCardNumber(String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new Regex("^[0-9\\s]{16}$").matches(StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null));
    }

    public final boolean isBalanceExceeded(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return card.getAppliedAmount() > card.getBalance();
    }

    public final boolean isOrderAmountExceeded(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return card.getAppliedAmount() > orderTotal;
    }

    public final boolean isAppliedAmountZero(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return DoubleExtensionsKt.isNotPositive(Double.valueOf(card.getAppliedAmount()));
    }

    public final boolean validateIssuer(String issuer) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        return clientSettingsHelper.isIssuerAllowed(issuer);
    }

    public final boolean validateIssuer(IssuerNameEnum issuer) {
        return clientSettingsHelper.isIssuerAllowed(String.valueOf(issuer));
    }

    private static final int luhnCheckValidation$sumDigits(int i) {
        return (i / 10) + (i % 10);
    }

    private final boolean luhnCheckValidation(String cardNumber) throws IOException {
        String string = StringsKt.reversed(cardNumber).toString();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < string.length()) {
            char cCharAt = string.charAt(i);
            int i3 = i2 + 1;
            if (i2 % 2 == 0) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "filterIndexedTo(StringBu…(), predicate).toString()");
        int iCharAt = 0;
        for (int i4 = 0; i4 < string2.length(); i4++) {
            iCharAt += string2.charAt(i4) - '0';
        }
        StringBuilder sb2 = new StringBuilder();
        int i5 = 0;
        int i6 = 0;
        while (i5 < string.length()) {
            char cCharAt2 = string.charAt(i5);
            int i7 = i6 + 1;
            if (i6 % 2 == 1) {
                sb2.append(cCharAt2);
            }
            i5++;
            i6 = i7;
        }
        String string3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "filterIndexedTo(StringBu…(), predicate).toString()");
        ArrayList arrayList = new ArrayList(string3.length());
        for (int i8 = 0; i8 < string3.length(); i8++) {
            arrayList.add(Integer.valueOf(luhnCheckValidation$sumDigits((string3.charAt(i8) - '0') * 2)));
        }
        return (iCharAt + CollectionsKt.sumOfInt(arrayList)) % 10 == 0;
    }

    public final boolean validateMonth(String date) {
        if (date != null && date.length() != 0) {
            try {
                int i = Integer.parseInt(StringsKt.take(StringsKt.replace$default(date, "/", "", false, 4, (Object) null), 2));
                if (1 <= i && i < 13) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public final boolean validateExpirationDate(String month, String year) {
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(year, "year");
        if (year.length() == 2 || year.length() == 4) {
            int i = Calendar.getInstance().get(1);
            int i2 = Calendar.getInstance().get(2) + 1;
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, i - 20);
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", locale);
            simpleDateFormat.set2DigitYearStart(calendar.getTime());
            String fullYear = new SimpleDateFormat("yyyy", locale).format(simpleDateFormat.parse(year));
            Intrinsics.checkNotNullExpressionValue(fullYear, "fullYear");
            if (Integer.parseInt(fullYear) > i) {
                return true;
            }
            if (Integer.parseInt(fullYear) == i && Integer.parseInt(month) >= i2) {
                return true;
            }
        }
        return false;
    }

    public final boolean validateExpirationDate(String expiryDate) {
        Date date;
        if (expiryDate == null) {
            return false;
        }
        try {
            int length = expiryDate.length();
            if (length == 4) {
                date = new SimpleDateFormat("MMyy", Locale.getDefault()).parse(expiryDate);
            } else {
                if (length != 6) {
                    return false;
                }
                date = new SimpleDateFormat("MMyyyy", Locale.getDefault()).parse(expiryDate);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            return calendar.get(1) > calendar2.get(1) || (calendar.get(1) == calendar2.get(1) && calendar.get(2) >= calendar2.get(2));
        } catch (ParseException unused) {
            return false;
        }
    }

    public final boolean validatePhone(String phone, boolean isUsOrCan) throws IOException {
        if (!financialSettingsHelper.getPhoneNumberRequired()) {
            return true;
        }
        if (phone != null) {
            StringBuilder sb = new StringBuilder();
            int length = phone.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = phone.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
            if (isUsOrCan) {
                return string.length() == 10;
            }
            int length2 = string.length();
            if (5 <= length2 && length2 < 16) {
                return true;
            }
        }
        return false;
    }

    public final boolean validatePostalCode(String postalCode, String country) {
        if (Intrinsics.areEqual(country, Locale.US.getCountry())) {
            if (postalCode != null) {
                getValidatorRules();
                throw null;
            }
            Country country2 = selectedCountry;
            return (country2 == null || country2.isPostalRequired()) ? false : true;
        }
        if (Intrinsics.areEqual(country, Locale.CANADA.getCountry())) {
            if (postalCode != null) {
                getValidatorRules();
                throw null;
            }
            Country country3 = selectedCountry;
            return (country3 == null || country3.isPostalRequired()) ? false : true;
        }
        if (Intrinsics.areEqual(country, Locale.UK.getCountry())) {
            if (postalCode != null) {
                getValidatorRules();
                throw null;
            }
            Country country4 = selectedCountry;
            return (country4 == null || country4.isPostalRequired()) ? false : true;
        }
        if (postalCode != null) {
            getValidatorRules();
            throw null;
        }
        Country country5 = selectedCountry;
        return (country5 == null || country5.isPostalRequired()) ? false : true;
    }

    public final boolean validateAddressLine(String addressLine) {
        if (addressLine == null) {
            return false;
        }
        INSTANCE.getValidatorRules();
        throw null;
    }

    public final boolean validateOtherAddressLine(String addressLine) {
        if (addressLine == null) {
            return true;
        }
        INSTANCE.getValidatorRules();
        throw null;
    }

    public final boolean validateCity(String city) {
        Intrinsics.checkNotNullParameter(city, "city");
        getValidatorRules();
        throw null;
    }

    public final String addSpacesToNumber(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (StringsKt.contains$default(number, " ", false, 2, (Object) null)) {
            return number;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = number.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(' ');
        String strSubstring2 = number.substring(4, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        sb.append(' ');
        String strSubstring3 = number.substring(8, 12);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring3);
        sb.append(' ');
        String strSubstring4 = number.substring(12);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring4);
        return sb.toString();
    }

    public final int getCvvLength(IssuerNameEnum issuerNameEnum) {
        return issuerNameEnum == IssuerNameEnum.AMX ? 4 : 3;
    }

    public final String addSlashToDate(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (StringsKt.contains$default(number, "/", false, 2, (Object) null)) {
            return number;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = number.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append('/');
        String strSubstring2 = number.substring(2, number.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    public final String addSlashToFourDigitDate(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (!StringsKt.contains$default(number, "/", false, 2, (Object) null)) {
            int length = number.length();
            if (length == 3) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = number.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('/');
                String strSubstring2 = number.substring(2, number.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring2);
                return sb.toString();
            }
            if (length == 4) {
                return convertToFourDigitYear(number);
            }
        }
        return number;
    }

    public final String convertToFourDigitYear(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (number.length() < 4) {
            return number;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = number.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append("/20");
        String strSubstring2 = number.substring(2, number.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    public final String getIconImageforDvic(String iconName, String sizeOfIcon) {
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(sizeOfIcon, "sizeOfIcon");
        Map<String, String> map = getContentCopyData().getImages().get(iconName);
        if (map != null) {
            return map.get(sizeOfIcon);
        }
        return null;
    }

    public final Map<String, String> getCardImages(String sizeOfIcon) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Intrinsics.checkNotNullParameter(sizeOfIcon, "sizeOfIcon");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = getContentCopyData().getImages().get("amx");
        String str12 = "";
        if (map == null || (str = map.get(sizeOfIcon)) == null) {
            str = "";
        }
        linkedHashMap.put("amx", str);
        Map<String, String> map2 = getContentCopyData().getImages().get("cup");
        if (map2 == null || (str2 = map2.get(sizeOfIcon)) == null) {
            str2 = "";
        }
        linkedHashMap.put("cup", str2);
        Map<String, String> map3 = getContentCopyData().getImages().get("din");
        if (map3 == null || (str3 = map3.get(sizeOfIcon)) == null) {
            str3 = "";
        }
        linkedHashMap.put("din", str3);
        Map<String, String> map4 = getContentCopyData().getImages().get("dnn");
        if (map4 == null || (str4 = map4.get(sizeOfIcon)) == null) {
            str4 = "";
        }
        linkedHashMap.put("dnn", str4);
        Map<String, String> map5 = getContentCopyData().getImages().get("dvis");
        if (map5 == null || (str5 = map5.get(sizeOfIcon)) == null) {
            str5 = "";
        }
        linkedHashMap.put("dvis", str5);
        Map<String, String> map6 = getContentCopyData().getImages().get("jcb");
        if (map6 == null || (str6 = map6.get(sizeOfIcon)) == null) {
            str6 = "";
        }
        linkedHashMap.put("jcb", str6);
        Map<String, String> map7 = getContentCopyData().getImages().get("mas");
        if (map7 == null || (str7 = map7.get(sizeOfIcon)) == null) {
            str7 = "";
        }
        linkedHashMap.put("mas", str7);
        Map<String, String> map8 = getContentCopyData().getImages().get("vis");
        if (map8 == null || (str8 = map8.get(sizeOfIcon)) == null) {
            str8 = "";
        }
        linkedHashMap.put("vis", str8);
        Map<String, String> map9 = getContentCopyData().getImages().get("visBrand");
        if (map9 == null || (str9 = map9.get(sizeOfIcon)) == null) {
            str9 = "";
        }
        linkedHashMap.put("visBrand", str9);
        Map<String, String> map10 = getContentCopyData().getImages().get("gc");
        if (map10 == null || (str10 = map10.get(sizeOfIcon)) == null) {
            str10 = "";
        }
        linkedHashMap.put("GIFT_CARD", str10);
        Map<String, String> map11 = getContentCopyData().getImages().get("sv");
        if (map11 != null && (str11 = map11.get(sizeOfIcon)) != null) {
            str12 = str11;
        }
        linkedHashMap.put("REWARDS_CARD", str12);
        return linkedHashMap;
    }

    public final int getMaxLengthCardholderName() {
        getValidatorRules();
        throw null;
    }

    public final String getErrorFromCopy(String field, String violatedRule) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(violatedRule, "violatedRule");
        Object obj = getContentCopyData().getValidationErrors().get(field);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get(violatedRule);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModel.Companion getCardCountLimits() throws UninitializedPropertyAccessException {
        PaymentViewModel.Companion companion = cardCountLimits;
        if (companion != null) {
            return companion;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardCountLimits");
        return null;
    }

    public final boolean checkMicroBlinkCompat(Context context, DpayErrorLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        try {
            RecognizerCompatibilityStatus recognizerCompatibilityStatus = RecognizerCompatibility.getRecognizerCompatibilityStatus(context);
            Intrinsics.checkNotNullExpressionValue(recognizerCompatibilityStatus, "getRecognizerCompatibilityStatus(context)");
            boolean z = true;
            if (recognizerCompatibilityStatus == RecognizerCompatibilityStatus.RECOGNIZER_SUPPORTED && RecognizerCompatibility.cameraHasAutofocus(CameraType.CAMERA_BACKFACE, context)) {
                FinancialSettingsHelper financialSettingsHelper2 = financialSettingsHelper;
                if (financialSettingsHelper2.getMircoBlinkKey().length() > 0) {
                    MicroblinkSDK.setLicenseKey(financialSettingsHelper2.getMircoBlinkKey(), "com.disney.wdpro", context);
                    return true;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Not Supported: ");
            sb.append(recognizerCompatibilityStatus.name());
            sb.append(", Key Available: ");
            FinancialSettingsHelper financialSettingsHelper3 = financialSettingsHelper;
            sb.append(financialSettingsHelper3.getMircoBlinkKey().length() > 0);
            LogInstrumentation.e("MicroBlink", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("MicroBlink Not Supported: ");
            sb2.append(recognizerCompatibilityStatus.name());
            sb2.append(", Key Available: ");
            if (financialSettingsHelper3.getMircoBlinkKey().length() <= 0) {
                z = false;
            }
            sb2.append(z);
            sendMicroBlinkErrorLogs(logger, sb2.toString());
            return false;
        } catch (Exception e) {
            LogInstrumentation.e("MicroBlink", "Invalid License Key" + e.getMessage());
            sendMicroBlinkErrorLogs(logger, "MicroBlink Invalid License Key" + e.getMessage());
            return false;
        }
    }

    public final void sendMicroBlinkErrorLogs(DpayErrorLogger dpayErrorLogger, String error) {
        Intrinsics.checkNotNullParameter(dpayErrorLogger, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        dpayErrorLogger.sendDeviceErrorLogs("micro-blink-error", 2, error);
    }

    public final void sendMicroBlinkLogs(DpayErrorLogger dpayErrorLogger, BlinkCardRecognizer.Result result) {
        Intrinsics.checkNotNullParameter(dpayErrorLogger, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        String cardNumber = result.getCardNumber();
        Intrinsics.checkNotNullExpressionValue(cardNumber, "result.cardNumber");
        if (cardNumber.length() > 0) {
            arrayList.add("cardNumber");
        }
        String originalDateString = result.getExpiryDate().getOriginalDateString();
        Intrinsics.checkNotNullExpressionValue(originalDateString, "result.expiryDate.originalDateString");
        if (originalDateString.length() > 0) {
            arrayList.add("expiryDate");
        }
        String cvv = result.getCvv();
        Intrinsics.checkNotNullExpressionValue(cvv, "result.cvv");
        if (cvv.length() > 0) {
            arrayList.add("cvv");
        }
        String owner = result.getOwner();
        Intrinsics.checkNotNullExpressionValue(owner, "result.owner");
        if (owner.length() > 0) {
            arrayList.add("cardHolder");
        }
        dpayErrorLogger.sendDeviceLogs("micro-blink-success", 4, new DpayDeviceIdHelper.DpayLogMessage(null, null, null, arrayList, 7, null));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: CardValidator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2", f = "CardValidator.kt", i = {}, l = {438}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CardValidator.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$2$1", f = "CardValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Instrumented
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws InterruptedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (CardValidator.dIdHelper != null) {
                    CardValidator cardValidator = CardValidator.INSTANCE;
                    if (!cardValidator.getDIdHelper().get_sentLogs() && !cardValidator.getDIdHelper().get_failedToLoad()) {
                        LogInstrumentation.d(coroutineScope.getClass().getName(), "Thread sleeping waiting for up to " + cardValidator.getFinancialSettingsHelper().getFraudDeviceIdWaitTime() + " seconds");
                        cardValidator.waitForDeviceId();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (BuildersKt.withContext(io, anonymousClass1, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r4, r1) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object provideDeviceInfo(CoroutineScope coroutineScope, String str, Function1<? super FraudParameter[], Unit> function1, FraudParameter[] fraudParameterArr, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        FraudParameter[] fraudParameterArr2;
        String str2;
        Function1<? super FraudParameter[], Unit> function2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = function1;
            fraudParameterArr2 = fraudParameterArr;
            anonymousClass1.L$2 = fraudParameterArr2;
            anonymousClass1.label = 1;
            if (jobLaunch$default.join(anonymousClass1) != coroutine_suspended) {
                str2 = str;
                function2 = function1;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            FraudParameter[] fraudParameterArr3 = (FraudParameter[]) anonymousClass1.L$2;
            function2 = (Function1) anonymousClass1.L$1;
            String str3 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            fraudParameterArr2 = fraudParameterArr3;
            str2 = str3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(function2, str2, fraudParameterArr2, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$3, reason: invalid class name */
    /* JADX INFO: compiled from: CardValidator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.CardValidator$provideDeviceInfo$3", f = "CardValidator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FraudParameter[] $additionalParameters;
        final /* synthetic */ Function1<FraudParameter[], Unit> $callBackFunction;
        final /* synthetic */ String $sessionToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super FraudParameter[], Unit> function1, String str, FraudParameter[] fraudParameterArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callBackFunction = function1;
            this.$sessionToken = str;
            this.$additionalParameters = fraudParameterArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$callBackFunction, this.$sessionToken, this.$additionalParameters, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0036  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CardValidator.dIdHelper != null) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getDIdHelper().get_sentLogs() && !cardValidator.getDIdHelper().get_failedToLoad()) {
                    this.$callBackFunction.invoke(cardValidator.getDIdHelper().appendDeviceFraudParameter(this.$sessionToken, this.$additionalParameters));
                } else {
                    this.$callBackFunction.invoke(this.$additionalParameters);
                }
            } else {
                this.$callBackFunction.invoke(this.$additionalParameters);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void waitForDeviceId() throws InterruptedException {
        for (long j = 0; Intrinsics.compare(j, financialSettingsHelper.getFraudDeviceIdWaitTime()) == -1 && !getDIdHelper().get_sentLogs(); j += (long) 200) {
            Thread.sleep(200L);
        }
    }
}
