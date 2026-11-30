package com.disney.wdpro.paymentsui.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.Content;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.Name;
import com.disney.wdpro.payments.models.Payment;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.SubContent.AddressData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.State;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0019\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\"\u0010#J%\u0010*\u001a\u0012\u0012\u000e\b\u0001\u0012\n )*\u0004\u0018\u00010(0(0'2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b*\u0010+J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020,¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b4\u0010\nJ\u000f\u00105\u001a\u0004\u0018\u00010,¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u0004\u0018\u00010,¢\u0006\u0004\b6\u00103J\u000f\u00107\u001a\u0004\u0018\u00010,¢\u0006\u0004\b7\u00103J\u000f\u00108\u001a\u0004\u0018\u00010,¢\u0006\u0004\b8\u00103J\u000f\u00109\u001a\u0004\u0018\u00010,¢\u0006\u0004\b9\u00103J\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:¢\u0006\u0004\b<\u0010=J\r\u0010?\u001a\u00020>¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020>¢\u0006\u0004\bA\u0010@J\r\u0010B\u001a\u00020>¢\u0006\u0004\bB\u0010@J\u0015\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020>¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020,¢\u0006\u0004\bG\u0010HJ'\u0010L\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020,2\u0006\u0010J\u001a\u00020,2\b\b\u0002\u0010K\u001a\u00020>¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\b¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020,¢\u0006\u0004\bU\u0010HJ\u0015\u0010W\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020,¢\u0006\u0004\bW\u0010HJ\u0015\u0010X\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020;¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020>¢\u0006\u0004\bZ\u0010@J\u000f\u0010]\u001a\u00020\u001bH\u0000¢\u0006\u0004\b[\u0010\\J\r\u0010^\u001a\u00020\u000b¢\u0006\u0004\b^\u0010\rJ\r\u0010_\u001a\u00020\u000b¢\u0006\u0004\b_\u0010\rJ\u0015\u0010`\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010'¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020>2\b\u0010N\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020\u000bH\u0000¢\u0006\u0004\bd\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0016\u0010h\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010j\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010i\u001a\u0004\bj\u0010@\"\u0004\bk\u0010ER(\u0010m\u001a\b\u0012\u0004\u0012\u00020,0l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR*\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010n\u001a\u0004\bu\u0010p\"\u0004\bv\u0010rR(\u0010x\u001a\b\u0012\u0004\u0012\u00020w0l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010n\u001a\u0004\by\u0010p\"\u0004\bz\u0010rR\u001d\u0010{\u001a\b\u0012\u0004\u0012\u00020>0l8\u0006¢\u0006\f\n\u0004\b{\u0010n\u001a\u0004\b|\u0010pR\u001d\u0010}\u001a\b\u0012\u0004\u0012\u00020>0l8\u0006¢\u0006\f\n\u0004\b}\u0010n\u001a\u0004\b~\u0010pR \u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0l8\u0006¢\u0006\r\n\u0004\b\u007f\u0010n\u001a\u0005\b\u0080\u0001\u0010pR\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\b0l8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010nR#\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R'\u0010\u0087\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u00103\"\u0005\b\u008a\u0001\u0010HR\u0019\u0010\u008b\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0088\u0001R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0093\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001\"\u0006\b\u0095\u0001\u0010\u0092\u0001R*\u0010\u0096\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u008e\u0001\u001a\u0006\b\u0097\u0001\u0010\u0090\u0001\"\u0006\b\u0098\u0001\u0010\u0092\u0001R*\u0010\u0099\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u008e\u0001\u001a\u0006\b\u009a\u0001\u0010\u0090\u0001\"\u0006\b\u009b\u0001\u0010\u0092\u0001R&\u0010\u009c\u0001\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010i\u001a\u0005\b\u009d\u0001\u0010@\"\u0005\b\u009e\u0001\u0010ER&\u0010\u009f\u0001\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010i\u001a\u0005\b \u0001\u0010@\"\u0005\b¡\u0001\u0010ER&\u0010¢\u0001\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010i\u001a\u0005\b£\u0001\u0010@\"\u0005\b¤\u0001\u0010ER&\u0010¥\u0001\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010i\u001a\u0005\b¥\u0001\u0010@\"\u0005\b¦\u0001\u0010ER\u0018\u0010§\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010iR\u0018\u0010¨\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010iR,\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020>0l8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010n\u001a\u0005\b©\u0001\u0010p\"\u0005\bª\u0001\u0010rR\u0019\u0010«\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001¨\u0006°\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Landroidx/lifecycle/r1;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;)V", "Lcom/disney/wdpro/payments/models/Address;", "createBlankAddress", "()Lcom/disney/wdpro/payments/models/Address;", "", "checkAddressValidity", "()V", "onCleared", "pauseListening", "resumeListening", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "event", "onCardTokenized", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;)V", "Lcom/disney/wdpro/payments/models/Guest;", "guest", "Lcom/disney/wdpro/payments/models/Content;", "content", "loadData", "(Lcom/disney/wdpro/payments/models/Guest;Lcom/disney/wdpro/payments/models/Content;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "(Lcom/disney/wdpro/payments/models/Guest;Lcom/disney/wdpro/payments/models/Content;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/payments/models/CardDetails;", "getPaymentCard", "()Lcom/disney/wdpro/payments/models/CardDetails;", PaymentsConstants.EXTRA_CARD_DETAILS, "updatePaymentCard$dpay_ui_release", "(Lcom/disney/wdpro/payments/models/CardDetails;)V", "updatePaymentCard", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "country", "", "Lcom/disney/wdpro/payments/models/SubContent/State;", "kotlin.jvm.PlatformType", "getStates", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)[Lcom/disney/wdpro/payments/models/SubContent/State;", "", PaymentsConstants.CARD_NUMBER, "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "getTokenizedCard", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;)V", "getPaymentErrorCodeFromBackend", "()Ljava/lang/String;", "getBillingAddress", "getCardHolderName", "getSecurityCode", "getExpirationDate", "getPhoneNumber", "getCountryCode", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "getCountryCodeList", "()Ljava/util/List;", "", "isSaveToProfile", "()Z", "isCardOnFile", "isReplacingCardOnFile", "save", "doSaveToProfile", "(Z)V", "securityCode", "updateSecurityCode", "(Ljava/lang/String;)V", "month", "year", "fourDigitYear", "updateExpDate", "(Ljava/lang/String;Ljava/lang/String;Z)V", "address", "updateAddress", "(Lcom/disney/wdpro/payments/models/Address;)V", "originalAddress", "updateAddressIfNeeded", "(Lcom/disney/wdpro/payments/models/Address;Lcom/disney/wdpro/payments/models/Address;)V", "name", "updateCardHolderName", "phoneNumber", "updatePhoneNumber", "updateCountryCode", "(Lcom/disney/wdpro/support/international_phone_numbers/e;)V", "checkExpirationDate", "makeDisplayCard$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "makeDisplayCard", "saveCard", "removeCard", "getCountryList", "()[Lcom/disney/wdpro/payments/models/SubContent/Country;", "isValidAddress", "(Lcom/disney/wdpro/payments/models/Address;)Z", "checkFormValidity$dpay_ui_release", "checkFormValidity", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "listening", "Z", "isUserLoggedIn", "setUserLoggedIn", "Landroidx/lifecycle/r0;", "encryptedCardNumber", "Landroidx/lifecycle/r0;", "getEncryptedCardNumber", "()Landroidx/lifecycle/r0;", "setEncryptedCardNumber", "(Landroidx/lifecycle/r0;)V", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "getIssuer", "setIssuer", "", "tokenizeError", "getTokenizeError", "setTokenizeError", "readyToAdd", "getReadyToAdd", "validAddress", "getValidAddress", "cardToSave", "getCardToSave", "_selectedBillingAddress", "Landroidx/lifecycle/m0;", "selectedBillingAddress", "Landroidx/lifecycle/m0;", "getSelectedBillingAddress", "()Landroidx/lifecycle/m0;", "phoneCountry", "Ljava/lang/String;", "getPhoneCountry", "setPhoneCountry", "errorCodeFromBackend", "Lcom/disney/wdpro/support/input/validation/e;", "creditCardValidator", "Lcom/disney/wdpro/support/input/validation/e;", "getCreditCardValidator", "()Lcom/disney/wdpro/support/input/validation/e;", "setCreditCardValidator", "(Lcom/disney/wdpro/support/input/validation/e;)V", "securityCodeValidator", "getSecurityCodeValidator", "setSecurityCodeValidator", "postalCodeValidator", "getPostalCodeValidator", "setPostalCodeValidator", "stateValidator", "getStateValidator", "setStateValidator", PaymentsConstants.EXTRA_EDIT_MODE, "getEditMode", "setEditMode", "showSaveCardOption", "getShowSaveCardOption", "setShowSaveCardOption", "showSecurityCode", "getShowSecurityCode", "setShowSecurityCode", "isDuplicate", "setDuplicate", "cardOnFile", "replacingCardOnFile", "isDisneyVisa", "setDisneyVisa", PaymentsConstants.EXTRA_PAY_WITH_CARD, "Lcom/disney/wdpro/payments/models/CardDetails;", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "addrData", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCreditCardEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1#2:408\n434#3:409\n507#3,5:410\n434#3:422\n507#3,5:423\n37#4,2:415\n18#4:417\n37#4,2:428\n1563#5:418\n1634#5,3:419\n*S KotlinDebug\n*F\n+ 1 CreditCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel\n*L\n122#1:409\n122#1:410,5\n321#1:422\n321#1:423,5\n214#1:415,2\n214#1:417\n372#1:428,2\n252#1:418\n252#1:419,3\n*E\n"})
public final class CreditCardEntryViewModel extends r1 {

    @NotNull
    private final r0<Address> _selectedBillingAddress;

    @Nullable
    private AddressData addrData;

    @NotNull
    private final StickyEventBus bus;
    private boolean cardOnFile;

    @NotNull
    private final r0<DisplayCard> cardToSave;

    @NotNull
    private com.disney.wdpro.support.input.validation.e creditCardValidator;
    private boolean editMode;

    @NotNull
    private r0<String> encryptedCardNumber;

    @NotNull
    private String errorCodeFromBackend;

    @NotNull
    private r0<Boolean> isDisneyVisa;
    private boolean isDuplicate;
    private boolean isUserLoggedIn;

    @NotNull
    private r0<IssuerNameEnum> issuer;
    private boolean listening;
    private CardDetails paymentCard;

    @NotNull
    private final PaymentsManager paymentsManager;

    @NotNull
    private String phoneCountry;

    @NotNull
    private com.disney.wdpro.support.input.validation.e postalCodeValidator;

    @NotNull
    private final r0<Boolean> readyToAdd;
    private boolean replacingCardOnFile;

    @NotNull
    private com.disney.wdpro.support.input.validation.e securityCodeValidator;

    @NotNull
    private final m0<Address> selectedBillingAddress;
    private boolean showSaveCardOption;
    private boolean showSecurityCode;

    @NotNull
    private com.disney.wdpro.support.input.validation.e stateValidator;

    @NotNull
    private r0<Throwable> tokenizeError;

    @NotNull
    private final r0<Boolean> validAddress;

    @Inject
    public CreditCardEntryViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull PaymentsManager paymentsManager) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        this.bus = stickyEventBus;
        this.paymentsManager = paymentsManager;
        resumeListening();
        this.encryptedCardNumber = new r0<>();
        this.issuer = new r0<>();
        this.tokenizeError = new r0<>();
        r0<Boolean> r0Var = new r0<>();
        Boolean bool = Boolean.FALSE;
        r0Var.setValue(bool);
        this.readyToAdd = r0Var;
        r0<Boolean> r0Var2 = new r0<>();
        r0Var2.setValue(bool);
        this.validAddress = r0Var2;
        this.cardToSave = new r0<>();
        r0<Address> r0Var3 = new r0<>();
        this._selectedBillingAddress = r0Var3;
        this.selectedBillingAddress = r0Var3;
        String country = Locale.US.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        this.phoneCountry = country;
        this.errorCodeFromBackend = PaymentsAnalyticsEventKt.E500;
        this.creditCardValidator = new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.viewmodel.a
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.creditCardValidator$lambda$0(this.a, str);
            }
        };
        this.securityCodeValidator = new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.viewmodel.b
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.securityCodeValidator$lambda$0(this.a, str);
            }
        };
        this.postalCodeValidator = new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.viewmodel.c
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.postalCodeValidator$lambda$0(this.a, str);
            }
        };
        this.stateValidator = new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.viewmodel.d
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.stateValidator$lambda$0(str);
            }
        };
        this.showSecurityCode = true;
        this.isDisneyVisa = new r0<>();
    }

    private final void checkAddressValidity() {
        r0<Boolean> r0Var = this.validAddress;
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        r0Var.setValue(Boolean.valueOf(isValidAddress(cardDetails.getBillingAddress())));
    }

    private final Address createBlankAddress() {
        return new Address("", "", "", "", "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean creditCardValidator$lambda$0(CreditCardEntryViewModel creditCardEntryViewModel, String str) {
        Intrinsics.checkNotNull(str);
        return Intrinsics.areEqual(new Regex("\\s").replace(str, ""), creditCardEntryViewModel.encryptedCardNumber.getValue()) || CardValidator.INSTANCE.validateCreditCardNumber(str);
    }

    public static /* synthetic */ void getTokenizedCard$default(CreditCardEntryViewModel creditCardEntryViewModel, String str, CardTypeEnum cardTypeEnum, int i, Object obj) {
        if ((i & 2) != 0) {
            cardTypeEnum = CardTypeEnum.CREDIT_CARD;
        }
        creditCardEntryViewModel.getTokenizedCard(str, cardTypeEnum);
    }

    public static /* synthetic */ void loadData$default(CreditCardEntryViewModel creditCardEntryViewModel, Guest guest, Content content, DisplayCard displayCard, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            displayCard = null;
        }
        creditCardEntryViewModel.loadData(guest, content, displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean postalCodeValidator$lambda$0(CreditCardEntryViewModel creditCardEntryViewModel, String str) {
        CardValidator cardValidator = CardValidator.INSTANCE;
        CardDetails cardDetails = creditCardEntryViewModel.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        Address billingAddress = cardDetails.getBillingAddress();
        return cardValidator.validatePostalCode(str, billingAddress != null ? billingAddress.getCountry() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean securityCodeValidator$lambda$0(CreditCardEntryViewModel creditCardEntryViewModel, String str) {
        return CardValidator.INSTANCE.validateSecurityCode(str, (IssuerNameEnum) creditCardEntryViewModel.issuer.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stateValidator$lambda$0(String str) {
        return CardValidator.INSTANCE.validateState(str);
    }

    public static /* synthetic */ void updateExpDate$default(CreditCardEntryViewModel creditCardEntryViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        creditCardEntryViewModel.updateExpDate(str, str2, z);
    }

    public final boolean checkExpirationDate() {
        if (this.paymentCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        }
        CardDetails cardDetails = this.paymentCard;
        CardDetails cardDetails2 = null;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        if (cardDetails.getExprDate() == null) {
            return false;
        }
        CardDetails cardDetails3 = this.paymentCard;
        if (cardDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails3 = null;
        }
        int length = cardDetails3.getExprDate().length();
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (length != cardValidator.getYearLength() + 2) {
            return false;
        }
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails4 = null;
        }
        int length2 = cardDetails4.getExprDate().length();
        if (length2 == 4) {
            CardDetails cardDetails5 = this.paymentCard;
            if (cardDetails5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails5 = null;
            }
            String exprDate = cardDetails5.getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate, "getExprDate(...)");
            String strTake = StringsKt.take(exprDate, 2);
            CardDetails cardDetails6 = this.paymentCard;
            if (cardDetails6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            } else {
                cardDetails2 = cardDetails6;
            }
            String exprDate2 = cardDetails2.getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate2, "getExprDate(...)");
            return cardValidator.validateExpirationDate(strTake, StringsKt.takeLast(exprDate2, 2));
        }
        if (length2 != 6) {
            return false;
        }
        CardDetails cardDetails7 = this.paymentCard;
        if (cardDetails7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails7 = null;
        }
        String exprDate3 = cardDetails7.getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate3, "getExprDate(...)");
        String strTake2 = StringsKt.take(exprDate3, 2);
        CardDetails cardDetails8 = this.paymentCard;
        if (cardDetails8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        } else {
            cardDetails2 = cardDetails8;
        }
        String exprDate4 = cardDetails2.getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate4, "getExprDate(...)");
        return cardValidator.validateExpirationDate(strTake2, StringsKt.takeLast(exprDate4, 4));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    public final void checkFormValidity$dpay_ui_release() {
        boolean zValidateSecurityCode;
        boolean z;
        if (this.showSecurityCode) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            CardDetails cardDetails = this.paymentCard;
            if (cardDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails = null;
            }
            zValidateSecurityCode = cardValidator.validateSecurityCode(cardDetails.getSecurityCode(), (IssuerNameEnum) this.issuer.getValue());
        } else {
            zValidateSecurityCode = true;
        }
        boolean zValidateIssuer = Intrinsics.areEqual(this.isDisneyVisa.getValue(), Boolean.TRUE) ? CardValidator.INSTANCE.validateIssuer(PaymentsConstants.DVIS) : CardValidator.INSTANCE.validateIssuer((IssuerNameEnum) this.issuer.getValue());
        r0<Boolean> r0Var = this.readyToAdd;
        CardDetails cardDetails2 = this.paymentCard;
        if (cardDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails2 = null;
        }
        String cardToken = cardDetails2.getCardToken();
        if (cardToken != null && !StringsKt.isBlank(cardToken) && zValidateIssuer) {
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails3 = null;
            }
            if (cardValidator2.validateCardHolderName(cardDetails3.getCardholderName())) {
                CardDetails cardDetails4 = this.paymentCard;
                if (cardDetails4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                    cardDetails4 = null;
                }
                if (cardValidator2.validateAddress(cardDetails4.getBillingAddress())) {
                    CardDetails cardDetails5 = this.paymentCard;
                    if (cardDetails5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                        cardDetails5 = null;
                    }
                    if (cardValidator2.validateMonth(cardDetails5.getExprDate()) && zValidateSecurityCode) {
                        CardDetails cardDetails6 = this.paymentCard;
                        if (cardDetails6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                            cardDetails6 = null;
                        }
                        Phone profilePhone = cardDetails6.getProfilePhone();
                        z = cardValidator2.validatePhone(profilePhone != null ? profilePhone.getPhoneNumber() : null, Intrinsics.areEqual(this.phoneCountry, Locale.US.getCountry()) || Intrinsics.areEqual(this.phoneCountry, Locale.CANADA.getCountry())) && checkExpirationDate() && !this.isDuplicate;
                    }
                }
            }
        }
        r0Var.setValue(Boolean.valueOf(z));
    }

    public final void doSaveToProfile(boolean save) {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        cardDetails.setSaveToProfile(save);
    }

    @Nullable
    public final Address getBillingAddress() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        return cardDetails.getBillingAddress();
    }

    @Nullable
    public final String getCardHolderName() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        return cardDetails.getCardholderName();
    }

    @NotNull
    public final r0<DisplayCard> getCardToSave() {
        return this.cardToSave;
    }

    @Nullable
    public final String getCountryCode() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        Phone profilePhone = cardDetails.getProfilePhone();
        if (profilePhone != null) {
            return profilePhone.getCountryCode();
        }
        return null;
    }

    @NotNull
    public final List<com.disney.wdpro.support.international_phone_numbers.e> getCountryCodeList() {
        List<Country> countries;
        AddressData addressData = this.addrData;
        if (addressData == null || (countries = addressData.getCountries()) == null) {
            return CollectionsKt.emptyList();
        }
        List<Country> list = countries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Country country : list) {
            arrayList.add(new com.disney.wdpro.support.international_phone_numbers.e(country.getName(), country.getIso2(), country.getPhonePrefix()));
        }
        return arrayList;
    }

    @Nullable
    public final Country[] getCountryList() {
        List<Country> countries;
        AddressData addressData = this.addrData;
        if (addressData == null || (countries = addressData.getCountries()) == null) {
            return null;
        }
        return (Country[]) countries.toArray(new Country[0]);
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.e getCreditCardValidator() {
        return this.creditCardValidator;
    }

    public final boolean getEditMode() {
        return this.editMode;
    }

    @NotNull
    public final r0<String> getEncryptedCardNumber() {
        return this.encryptedCardNumber;
    }

    @Nullable
    public final String getExpirationDate() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        return cardDetails.getExprDate();
    }

    @NotNull
    public final r0<IssuerNameEnum> getIssuer() {
        return this.issuer;
    }

    @NotNull
    public final CardDetails getPaymentCard() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails != null) {
            return cardDetails;
        }
        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getPaymentErrorCodeFromBackend, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    @NotNull
    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    @Nullable
    public final String getPhoneNumber() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        Phone profilePhone = cardDetails.getProfilePhone();
        if (profilePhone != null) {
            return profilePhone.getPhoneNumber();
        }
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.e getPostalCodeValidator() {
        return this.postalCodeValidator;
    }

    @NotNull
    public final r0<Boolean> getReadyToAdd() {
        return this.readyToAdd;
    }

    @Nullable
    public final String getSecurityCode() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        return cardDetails.getSecurityCode();
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.e getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    @NotNull
    public final m0<Address> getSelectedBillingAddress() {
        return this.selectedBillingAddress;
    }

    public final boolean getShowSaveCardOption() {
        return this.showSaveCardOption;
    }

    public final boolean getShowSecurityCode() {
        return this.showSecurityCode;
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.e getStateValidator() {
        return this.stateValidator;
    }

    @NotNull
    public final State[] getStates(@NotNull Country country) {
        Map<String, List<State>> states;
        List<State> list;
        Intrinsics.checkNotNullParameter(country, "country");
        AddressData addressData = this.addrData;
        State[] stateArr = (addressData == null || (states = addressData.getStates()) == null || (list = states.get(country.getIso2())) == null) ? null : (State[]) list.toArray(new State[0]);
        return stateArr == null ? new State[0] : stateArr;
    }

    @NotNull
    public final r0<Throwable> getTokenizeError() {
        return this.tokenizeError;
    }

    public final void getTokenizedCard(@NotNull String cardNumber, @NotNull CardTypeEnum cardType) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (CardValidator.INSTANCE.validateCreditCardNumber(cardNumber)) {
            this.paymentsManager.tokenizeCreditCard(cardNumber);
        }
    }

    @NotNull
    public final r0<Boolean> getValidAddress() {
        return this.validAddress;
    }

    /* JADX INFO: renamed from: isCardOnFile, reason: from getter */
    public final boolean getCardOnFile() {
        return this.cardOnFile;
    }

    @NotNull
    public final r0<Boolean> isDisneyVisa() {
        return this.isDisneyVisa;
    }

    /* JADX INFO: renamed from: isDuplicate, reason: from getter */
    public final boolean getIsDuplicate() {
        return this.isDuplicate;
    }

    /* JADX INFO: renamed from: isReplacingCardOnFile, reason: from getter */
    public final boolean getReplacingCardOnFile() {
        return this.replacingCardOnFile;
    }

    public final boolean isSaveToProfile() {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        return cardDetails.isSaveToProfile();
    }

    /* JADX INFO: renamed from: isUserLoggedIn, reason: from getter */
    public final boolean getIsUserLoggedIn() {
        return this.isUserLoggedIn;
    }

    public final boolean isValidAddress(@Nullable Address address) {
        return CardValidator.INSTANCE.validateAddress(address);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
    public final void loadData(@NotNull Guest guest, @Nullable Content content) throws IOException {
        String iso2;
        AddressData addressData;
        List<Country> countries;
        Intrinsics.checkNotNullParameter(guest, "guest");
        Object obj = null;
        this.addrData = content != null ? content.getAddressData() : null;
        CardDetails.CardDetailsBuilder cardDetailsBuilder = new CardDetails.CardDetailsBuilder();
        if (guest.getFirstName() != null && guest.getLastName() != null) {
            String firstName = guest.getFirstName();
            String middleInitial = guest.getMiddleInitial();
            cardDetailsBuilder.setCardholderName(firstName + " " + ((middleInitial == null || middleInitial.length() == 0) ? "" : guest.getMiddleInitial() + " ") + guest.getLastName());
        }
        Address address = guest.getAddress();
        if (address != null) {
            cardDetailsBuilder.setBillingAddress(address);
            this._selectedBillingAddress.setValue(address);
        }
        String phone = guest.getPhone();
        boolean z = false;
        if (phone != null) {
            String countryCode = guest.getCountryCode();
            StringBuilder sb = new StringBuilder();
            int length = phone.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = phone.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            cardDetailsBuilder.setProfilePhone(new Phone(countryCode, sb.toString()));
            if (content == null || (addressData = content.getAddressData()) == null || (countries = addressData.getCountries()) == null) {
                iso2 = PaymentsConstants.US;
            } else {
                for (Object obj2 : countries) {
                    String phonePrefix = ((Country) obj2).getPhonePrefix();
                    String countryCode2 = guest.getCountryCode();
                    Intrinsics.checkNotNullExpressionValue(countryCode2, "getCountryCode(...)");
                    if (Intrinsics.areEqual(phonePrefix, StringsKt.replace$default(countryCode2, "+", "", false, 4, (Object) null))) {
                        obj = obj2;
                        break;
                    }
                }
                Country country = (Country) obj;
                if (country == null || (iso2 = country.getIso2()) == null) {
                    iso2 = PaymentsConstants.US;
                }
            }
            this.phoneCountry = iso2;
        }
        String swid = guest.getSwid();
        if (swid != null && swid.length() > 0) {
            z = true;
        }
        this.isUserLoggedIn = z;
        CardDetails cardDetailsBuild = cardDetailsBuilder.build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "build(...)");
        updatePaymentCard$dpay_ui_release(cardDetailsBuild);
        List<CardToken> cardsOnFile = guest.getCardsOnFile();
        Intrinsics.checkNotNullExpressionValue(cardsOnFile, "getCardsOnFile(...)");
        if (cardsOnFile.isEmpty()) {
            return;
        }
        this.replacingCardOnFile = true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    @NotNull
    public final DisplayCard makeDisplayCard$dpay_ui_release() {
        CardDetails cardDetails;
        CardDetails cardDetails2;
        CardDetails cardDetails3 = this.paymentCard;
        if (cardDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails3 = null;
        }
        if (cardDetails3.getBillingAddress().getAddressLine2() != null) {
            CardDetails cardDetails4 = this.paymentCard;
            if (cardDetails4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails4 = null;
            }
            String addressLine2 = cardDetails4.getBillingAddress().getAddressLine2();
            Intrinsics.checkNotNullExpressionValue(addressLine2, "getAddressLine2(...)");
            if (StringsKt.isBlank(addressLine2)) {
                cardDetails2 = this.paymentCard;
                if (cardDetails2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                    cardDetails2 = null;
                }
                cardDetails2.getBillingAddress().setAddressLine2(null);
            } else {
                CardDetails cardDetails5 = this.paymentCard;
                if (cardDetails5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                    cardDetails5 = null;
                }
                String addressLine3 = cardDetails5.getBillingAddress().getAddressLine2();
                Intrinsics.checkNotNullExpressionValue(addressLine3, "getAddressLine2(...)");
                if (addressLine3.length() == 0) {
                    cardDetails2 = this.paymentCard;
                    if (cardDetails2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                        cardDetails2 = null;
                    }
                    cardDetails2.getBillingAddress().setAddressLine2(null);
                }
            }
        }
        String str = (String) this.encryptedCardNumber.getValue();
        if (str != null) {
            CardDetails cardDetails6 = this.paymentCard;
            if (cardDetails6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails6 = null;
            }
            cardDetails6.setCardDisplayNumber(str);
        }
        String str2 = (String) this.encryptedCardNumber.getValue();
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        IssuerNameEnum issuerNameEnum = (IssuerNameEnum) this.issuer.getValue();
        CardDetails cardDetails7 = this.paymentCard;
        if (cardDetails7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        } else {
            cardDetails = cardDetails7;
        }
        Boolean bool = (Boolean) this.isDisneyVisa.getValue();
        return new DisplayCard(str3, issuerNameEnum, cardDetails, bool != null ? bool.booleanValue() : false, this.cardOnFile, false, this.phoneCountry, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 0.0d, false, false, false, false, 2097056, null);
    }

    @Subscribe
    public final void onCardTokenized(@NotNull PaymentsManager.TokenizeCreditEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CardDetails cardDetails = null;
        if (!event.isSuccess()) {
            LogInstrumentation.w("Tokenize", "Failed to tokenize", event.getThrowable());
            j0 throwable = event.getThrowable();
            j0 j0Var = throwable instanceof j0 ? throwable : null;
            this.errorCodeFromBackend = String.valueOf(j0Var != null ? Integer.valueOf(j0Var.getStatusCode()) : null);
            this.tokenizeError.setValue(event.getThrowable());
            return;
        }
        this.isDisneyVisa.setValue(Boolean.valueOf(((TokenizedCard) event.getPayload()).isDisneyVisa()));
        CardDetails cardDetails2 = this.paymentCard;
        if (cardDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails2 = null;
        }
        cardDetails2.setCardToken(((TokenizedCard) event.getPayload()).getToken());
        CardDetails cardDetails3 = this.paymentCard;
        if (cardDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails3 = null;
        }
        cardDetails3.setCardProductName(((TokenizedCard) event.getPayload()).getCardProductName());
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        } else {
            cardDetails = cardDetails4;
        }
        cardDetails.setType(((TokenizedCard) event.getPayload()).getType());
        this.issuer.setValue(((TokenizedCard) event.getPayload()).getIssuer());
        this.encryptedCardNumber.setValue(((TokenizedCard) event.getPayload()).getDisplayCardNumber());
    }

    protected void onCleared() {
        super.onCleared();
        pauseListening();
    }

    public final void pauseListening() {
        if (this.listening) {
            this.listening = false;
            this.bus.unregister(this);
        }
    }

    public final void removeCard() {
        this.editMode = false;
        this.encryptedCardNumber.setValue((Object) null);
        this.issuer.setValue((Object) null);
        this.cardToSave.setValue((Object) null);
        this.cardOnFile = false;
    }

    public final void resumeListening() {
        if (this.listening) {
            return;
        }
        this.bus.register(this);
        this.listening = true;
    }

    public final void saveCard() {
        this.cardToSave.setValue(makeDisplayCard$dpay_ui_release());
    }

    public final void setCreditCardValidator(@NotNull com.disney.wdpro.support.input.validation.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.creditCardValidator = eVar;
    }

    public final void setDisneyVisa(@NotNull r0<Boolean> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.isDisneyVisa = r0Var;
    }

    public final void setDuplicate(boolean z) {
        this.isDuplicate = z;
    }

    public final void setEditMode(boolean z) {
        this.editMode = z;
    }

    public final void setEncryptedCardNumber(@NotNull r0<String> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.encryptedCardNumber = r0Var;
    }

    public final void setIssuer(@NotNull r0<IssuerNameEnum> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.issuer = r0Var;
    }

    public final void setPhoneCountry(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phoneCountry = str;
    }

    public final void setPostalCodeValidator(@NotNull com.disney.wdpro.support.input.validation.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.postalCodeValidator = eVar;
    }

    public final void setSecurityCodeValidator(@NotNull com.disney.wdpro.support.input.validation.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.securityCodeValidator = eVar;
    }

    public final void setShowSaveCardOption(boolean z) {
        this.showSaveCardOption = z;
    }

    public final void setShowSecurityCode(boolean z) {
        this.showSecurityCode = z;
    }

    public final void setStateValidator(@NotNull com.disney.wdpro.support.input.validation.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.stateValidator = eVar;
    }

    public final void setTokenizeError(@NotNull r0<Throwable> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.tokenizeError = r0Var;
    }

    public final void setUserLoggedIn(boolean z) {
        this.isUserLoggedIn = z;
    }

    public final void updateAddress(@NotNull Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        cardDetails.setBillingAddress(address);
        this._selectedBillingAddress.setValue(address);
        checkAddressValidity();
        checkFormValidity$dpay_ui_release();
    }

    public final void updateAddressIfNeeded(@NotNull Address address, @Nullable Address originalAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (originalAddress != null) {
            CardDetails cardDetails = this.paymentCard;
            if (cardDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails = null;
            }
            if (!Intrinsics.areEqual(cardDetails.getBillingAddress(), originalAddress) && this.isUserLoggedIn) {
                return;
            }
        }
        updateAddress(address);
    }

    public final void updateCardHolderName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        cardDetails.setCardholderName(name);
        checkFormValidity$dpay_ui_release();
    }

    public final void updateCountryCode(@NotNull com.disney.wdpro.support.international_phone_numbers.e country) {
        Intrinsics.checkNotNullParameter(country, "country");
        String strA = country.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getCode(...)");
        this.phoneCountry = strA;
        CardDetails cardDetails = this.paymentCard;
        CardDetails cardDetails2 = null;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        if (cardDetails.getProfilePhone() == null) {
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails3 = null;
            }
            cardDetails3.setProfilePhone(new Phone("", ""));
        }
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        } else {
            cardDetails2 = cardDetails4;
        }
        cardDetails2.getProfilePhone().setCountryCode(country.b());
        checkFormValidity$dpay_ui_release();
    }

    public final void updateExpDate(@NotNull String month, @NotNull String year, boolean fourDigitYear) {
        String str;
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(year, "year");
        if (fourDigitYear) {
            str = month + year;
        } else {
            str = StringsKt.padStart(month, 2, '0') + year;
        }
        if (str != null) {
            CardDetails cardDetails = this.paymentCard;
            if (cardDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails = null;
            }
            cardDetails.setExprDate(str);
        }
        checkFormValidity$dpay_ui_release();
    }

    public final void updatePaymentCard$dpay_ui_release(@NotNull CardDetails cardDetails) {
        Intrinsics.checkNotNullParameter(cardDetails, PaymentsConstants.EXTRA_CARD_DETAILS);
        Address billingAddress = cardDetails.getBillingAddress();
        Address address = billingAddress != null ? new Address(billingAddress.getPostalCode(), billingAddress.getStateProvince(), billingAddress.getAddressLine1(), billingAddress.getAddressLine2(), billingAddress.getCountry(), billingAddress.getCity()) : createBlankAddress();
        CardDetails cardDetailsBuild = new CardDetails.CardDetailsBuilder().setSaveToProfile(cardDetails.isSaveToProfile()).setObtainedFromCamera(cardDetails.isObtainedFromCamera()).setCardToken(cardDetails.getCardToken()).setTokenVault(cardDetails.getTokenVault()).setSecurityCode(cardDetails.getSecurityCode()).setType(cardDetails.getType()).setExprDate(cardDetails.getExprDate()).setCardholderName(cardDetails.getCardholderName()).setBillingAddress(address).setAmount(cardDetails.getAmount()).setProfileName(cardDetails.getProfileName() != null ? new Name(cardDetails.getProfileName().getFirstName(), cardDetails.getProfileName().getMiddleInitial(), cardDetails.getProfileName().getLastName()) : null).setProfilePhone(cardDetails.getProfilePhone() != null ? new Phone(cardDetails.getProfilePhone().getCountryCode(), cardDetails.getProfilePhone().getPhoneNumber()) : null).setProfileEmail(cardDetails.getProfileEmail()).setScheduled(cardDetails.getScheduled() != null ? new Payment(cardDetails.getScheduled().getAmount(), cardDetails.getScheduled().getDate()) : null).setType(cardDetails.getType()).setWalletDefault(cardDetails.isWalletDefault()).setWalletEdit(cardDetails.isWalletEdit()).setBackup(cardDetails.isBackup()).setFromChargeAccount(cardDetails.isFromChargeAccount()).setStoredCard(cardDetails.isStoredCard()).setCardProductName(cardDetails.getCardProductName()).setCardDisplayNumber(cardDetails.getCardDisplayNumber()).setIssuer(cardDetails.getIssuer()).setRemovable(cardDetails.getRemovable()).build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "build(...)");
        this.paymentCard = cardDetailsBuild;
        this._selectedBillingAddress.setValue(address);
    }

    public final void updatePhoneNumber(@NotNull String phoneNumber) throws IOException {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        CardDetails cardDetails = this.paymentCard;
        CardDetails cardDetails2 = null;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        if (cardDetails.getProfilePhone() == null) {
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                cardDetails3 = null;
            }
            cardDetails3.setProfilePhone(new Phone("", ""));
        }
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
        } else {
            cardDetails2 = cardDetails4;
        }
        Phone profilePhone = cardDetails2.getProfilePhone();
        StringBuilder sb = new StringBuilder();
        int length = phoneNumber.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = phoneNumber.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        profilePhone.setPhoneNumber(sb.toString());
        checkFormValidity$dpay_ui_release();
    }

    public final void updateSecurityCode(@NotNull String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            cardDetails = null;
        }
        cardDetails.setSecurityCode(securityCode);
        checkFormValidity$dpay_ui_release();
    }

    public final void loadData(@NotNull Guest guest, @Nullable Content content, @Nullable DisplayCard displayCard) throws IOException {
        Intrinsics.checkNotNullParameter(guest, "guest");
        loadData(guest, content);
        if (displayCard != null) {
            CardDetails cardDetails = null;
            if (displayCard.getDetails().getProfilePhone() == null) {
                CardDetails details = displayCard.getDetails();
                CardDetails cardDetails2 = this.paymentCard;
                if (cardDetails2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                    cardDetails2 = null;
                }
                details.setProfilePhone(cardDetails2.getProfilePhone());
            } else {
                this.phoneCountry = displayCard.getPhoneCountry();
            }
            if (displayCard.getDetails().isObtainedFromCamera() && !this.editMode) {
                CardDetails cardDetails3 = this.paymentCard;
                if (cardDetails3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                    cardDetails3 = null;
                }
                cardDetails3.setObtainedFromCamera(true);
                String cardholderName = displayCard.getDetails().getCardholderName();
                if (cardholderName != null) {
                    CardDetails cardDetails4 = this.paymentCard;
                    if (cardDetails4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                        cardDetails4 = null;
                    }
                    cardDetails4.setCardholderName(cardholderName);
                }
                String exprDate = displayCard.getDetails().getExprDate();
                if (exprDate != null) {
                    CardDetails cardDetails5 = this.paymentCard;
                    if (cardDetails5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                        cardDetails5 = null;
                    }
                    cardDetails5.setExprDate(exprDate);
                }
                String securityCode = displayCard.getDetails().getSecurityCode();
                if (securityCode != null) {
                    CardDetails cardDetails6 = this.paymentCard;
                    if (cardDetails6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
                        cardDetails6 = null;
                    }
                    cardDetails6.setSecurityCode(securityCode);
                }
                getTokenizedCard$default(this, displayCard.getDisplayNumber(), null, 2, null);
                return;
            }
            displayCard.getDetails().setCardDisplayNumber(displayCard.getDisplayNumber());
            displayCard.getDetails().setIssuer(displayCard.getIssuer());
            updatePaymentCard$dpay_ui_release(displayCard.getDetails());
            boolean zIsCardOnFile = displayCard.isCardOnFile();
            this.cardOnFile = zIsCardOnFile;
            this.replacingCardOnFile = !zIsCardOnFile && this.replacingCardOnFile;
            this.encryptedCardNumber.setValue(displayCard.getDisplayNumber());
            this.isDisneyVisa.setValue(Boolean.valueOf(displayCard.isDisneyVisa()));
            this.issuer.setValue(displayCard.getIssuer());
            CardDetails cardDetails7 = this.paymentCard;
            if (cardDetails7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_WITH_CARD);
            } else {
                cardDetails = cardDetails7;
            }
            cardDetails.setSecurityCode("");
        }
    }
}
