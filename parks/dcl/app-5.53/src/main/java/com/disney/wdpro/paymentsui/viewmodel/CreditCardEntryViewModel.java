package com.disney.wdpro.paymentsui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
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
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CreditCardEntryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0019\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\"\u0010#J%\u0010*\u001a\u0012\u0012\u000e\b\u0001\u0012\n )*\u0004\u0018\u00010(0(0'2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b*\u0010+J+\u00101\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010,¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020,¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u0004\u0018\u00010,¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u0004\u0018\u00010,¢\u0006\u0004\b7\u00104J\u000f\u00108\u001a\u0004\u0018\u00010,¢\u0006\u0004\b8\u00104J\u000f\u00109\u001a\u0004\u0018\u00010,¢\u0006\u0004\b9\u00104J\u000f\u0010:\u001a\u0004\u0018\u00010,¢\u0006\u0004\b:\u00104J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020?¢\u0006\u0004\bB\u0010AJ\r\u0010C\u001a\u00020?¢\u0006\u0004\bC\u0010AJ\u0015\u0010E\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020?¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020,¢\u0006\u0004\bH\u0010IJ'\u0010M\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020,2\u0006\u0010K\u001a\u00020,2\b\b\u0002\u0010L\u001a\u00020?¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\b¢\u0006\u0004\bP\u0010QJ\u001f\u0010S\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020,¢\u0006\u0004\bV\u0010IJ\u0015\u0010X\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020,¢\u0006\u0004\bX\u0010IJ\u0015\u0010Y\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020<¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020?¢\u0006\u0004\b[\u0010AJ\u000f\u0010^\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\\\u0010]J\r\u0010_\u001a\u00020\u000b¢\u0006\u0004\b_\u0010\rJ\r\u0010`\u001a\u00020\u000b¢\u0006\u0004\b`\u0010\rJ\u0013\u0010a\u001a\b\u0012\u0004\u0012\u00020%0'¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020?2\b\u0010O\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bc\u0010dJ\u000f\u0010f\u001a\u00020\u000bH\u0000¢\u0006\u0004\be\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010hR\u0016\u0010i\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\"\u0010k\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010j\u001a\u0004\bk\u0010A\"\u0004\bl\u0010FR(\u0010n\u001a\b\u0012\u0004\u0012\u00020,0m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR*\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010o\u001a\u0004\bv\u0010q\"\u0004\bw\u0010sR(\u0010y\u001a\b\u0012\u0004\u0012\u00020x0m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010o\u001a\u0004\bz\u0010q\"\u0004\b{\u0010sR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020?0m8\u0006¢\u0006\f\n\u0004\b|\u0010o\u001a\u0004\b}\u0010qR\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020?0m8\u0006¢\u0006\f\n\u0004\b~\u0010o\u001a\u0004\b\u007f\u0010qR\"\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0m8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010o\u001a\u0005\b\u0081\u0001\u0010qR\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\b0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010oR#\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0083\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R'\u0010\u0088\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\b\u008a\u0001\u00104\"\u0005\b\u008b\u0001\u0010IR\u0019\u0010\u008c\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0089\u0001R*\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0094\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u008f\u0001\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001\"\u0006\b\u0096\u0001\u0010\u0093\u0001R*\u0010\u0097\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u008f\u0001\u001a\u0006\b\u0098\u0001\u0010\u0091\u0001\"\u0006\b\u0099\u0001\u0010\u0093\u0001R*\u0010\u009a\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u008f\u0001\u001a\u0006\b\u009b\u0001\u0010\u0091\u0001\"\u0006\b\u009c\u0001\u0010\u0093\u0001R&\u0010\u009d\u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010j\u001a\u0005\b\u009e\u0001\u0010A\"\u0005\b\u009f\u0001\u0010FR&\u0010 \u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b \u0001\u0010j\u001a\u0005\b¡\u0001\u0010A\"\u0005\b¢\u0001\u0010FR&\u0010£\u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b£\u0001\u0010j\u001a\u0005\b¤\u0001\u0010A\"\u0005\b¥\u0001\u0010FR&\u0010¦\u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010j\u001a\u0005\b¦\u0001\u0010A\"\u0005\b§\u0001\u0010FR\u0018\u0010¨\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010jR\u0018\u0010©\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010jR,\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020?0m8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bª\u0001\u0010o\u001a\u0005\bª\u0001\u0010q\"\u0005\b«\u0001\u0010sR\u0019\u0010¬\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001a\u0010¯\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001¨\u0006±\u0001"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;)V", "Lcom/disney/wdpro/payments/models/Address;", "createBlankAddress", "()Lcom/disney/wdpro/payments/models/Address;", "", "checkAddressValidity", "()V", "onCleared", "pauseListening", "resumeListening", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "event", "onCardTokenized", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;)V", "Lcom/disney/wdpro/payments/models/Guest;", "guest", "Lcom/disney/wdpro/payments/models/Content;", "content", "loadData", "(Lcom/disney/wdpro/payments/models/Guest;Lcom/disney/wdpro/payments/models/Content;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "(Lcom/disney/wdpro/payments/models/Guest;Lcom/disney/wdpro/payments/models/Content;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/payments/models/CardDetails;", "getPaymentCard", "()Lcom/disney/wdpro/payments/models/CardDetails;", "cardDetails", "updatePaymentCard$dpay_ui_release", "(Lcom/disney/wdpro/payments/models/CardDetails;)V", "updatePaymentCard", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "country", "", "Lcom/disney/wdpro/payments/models/SubContent/State;", "kotlin.jvm.PlatformType", "getStates", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)[Lcom/disney/wdpro/payments/models/SubContent/State;", "", "cardNumber", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "reCapToken", "getTokenizedCard", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Ljava/lang/String;)V", "getPaymentErrorCodeFromBackend", "()Ljava/lang/String;", "getBillingAddress", "getCardHolderName", "getSecurityCode", "getExpirationDate", "getPhoneNumber", "getCountryCode", "", "Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "getCountryCodeList", "()Ljava/util/List;", "", "isSaveToProfile", "()Z", "isCardOnFile", "isReplacingCardOnFile", "save", "doSaveToProfile", "(Z)V", "securityCode", "updateSecurityCode", "(Ljava/lang/String;)V", "month", "year", "fourDigitYear", "updateExpDate", "(Ljava/lang/String;Ljava/lang/String;Z)V", "address", "updateAddress", "(Lcom/disney/wdpro/payments/models/Address;)V", "originalAddress", "updateAddressIfNeeded", "(Lcom/disney/wdpro/payments/models/Address;Lcom/disney/wdpro/payments/models/Address;)V", "name", "updateCardHolderName", "phoneNumber", "updatePhoneNumber", "updateCountryCode", "(Lcom/disney/wdpro/support/international_phone_numbers/UICountry;)V", "checkExpirationDate", "makeDisplayCard$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "makeDisplayCard", "saveCard", "removeCard", "getCountryList", "()[Lcom/disney/wdpro/payments/models/SubContent/Country;", "isValidAddress", "(Lcom/disney/wdpro/payments/models/Address;)Z", "checkFormValidity$dpay_ui_release", "checkFormValidity", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "listening", "Z", "isUserLoggedIn", "setUserLoggedIn", "Landroidx/lifecycle/MutableLiveData;", "encryptedCardNumber", "Landroidx/lifecycle/MutableLiveData;", "getEncryptedCardNumber", "()Landroidx/lifecycle/MutableLiveData;", "setEncryptedCardNumber", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "getIssuer", "setIssuer", "", "tokenizeError", "getTokenizeError", "setTokenizeError", "readyToAdd", "getReadyToAdd", "validAddress", "getValidAddress", "cardToSave", "getCardToSave", "_selectedBillingAddress", "Landroidx/lifecycle/LiveData;", "selectedBillingAddress", "Landroidx/lifecycle/LiveData;", "getSelectedBillingAddress", "()Landroidx/lifecycle/LiveData;", "phoneCountry", "Ljava/lang/String;", "getPhoneCountry", "setPhoneCountry", "errorCodeFromBackend", "Lcom/disney/wdpro/support/input/validation/Validator;", "creditCardValidator", "Lcom/disney/wdpro/support/input/validation/Validator;", "getCreditCardValidator", "()Lcom/disney/wdpro/support/input/validation/Validator;", "setCreditCardValidator", "(Lcom/disney/wdpro/support/input/validation/Validator;)V", "securityCodeValidator", "getSecurityCodeValidator", "setSecurityCodeValidator", "postalCodeValidator", "getPostalCodeValidator", "setPostalCodeValidator", "stateValidator", "getStateValidator", "setStateValidator", "editMode", "getEditMode", "setEditMode", "showSaveCardOption", "getShowSaveCardOption", "setShowSaveCardOption", "showSecurityCode", "getShowSecurityCode", "setShowSecurityCode", "isDuplicate", "setDuplicate", "cardOnFile", "replacingCardOnFile", "isDisneyVisa", "setDisneyVisa", "paymentCard", "Lcom/disney/wdpro/payments/models/CardDetails;", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "addrData", "Lcom/disney/wdpro/payments/models/SubContent/AddressData;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class CreditCardEntryViewModel extends ViewModel {
    private final MutableLiveData<Address> _selectedBillingAddress;
    private AddressData addrData;
    private final StickyEventBus bus;
    private boolean cardOnFile;
    private final MutableLiveData<DisplayCard> cardToSave;
    private Validator creditCardValidator;
    private boolean editMode;
    private MutableLiveData<String> encryptedCardNumber;
    private String errorCodeFromBackend;
    private MutableLiveData<Boolean> isDisneyVisa;
    private boolean isDuplicate;
    private boolean isUserLoggedIn;
    private MutableLiveData<IssuerNameEnum> issuer;
    private boolean listening;
    private CardDetails paymentCard;
    private final PaymentsManager paymentsManager;
    private String phoneCountry;
    private Validator postalCodeValidator;
    private final MutableLiveData<Boolean> readyToAdd;
    private boolean replacingCardOnFile;
    private Validator securityCodeValidator;
    private final LiveData<Address> selectedBillingAddress;
    private boolean showSaveCardOption;
    private boolean showSecurityCode;
    private Validator stateValidator;
    private MutableLiveData<Throwable> tokenizeError;
    private final MutableLiveData<Boolean> validAddress;

    @Inject
    public CreditCardEntryViewModel(StickyEventBus bus, PaymentsManager paymentsManager) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        this.bus = bus;
        this.paymentsManager = paymentsManager;
        resumeListening();
        this.encryptedCardNumber = new MutableLiveData<>();
        this.issuer = new MutableLiveData<>();
        this.tokenizeError = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.readyToAdd = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.validAddress = mutableLiveData2;
        this.cardToSave = new MutableLiveData<>();
        MutableLiveData<Address> mutableLiveData3 = new MutableLiveData<>();
        this._selectedBillingAddress = mutableLiveData3;
        this.selectedBillingAddress = mutableLiveData3;
        String country = Locale.US.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "US.country");
        this.phoneCountry = country;
        this.errorCodeFromBackend = "500";
        this.creditCardValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel$$ExternalSyntheticLambda0
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.creditCardValidator$lambda$2(this.f$0, str);
            }
        };
        this.securityCodeValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel$$ExternalSyntheticLambda1
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.securityCodeValidator$lambda$3(this.f$0, str);
            }
        };
        this.postalCodeValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel$$ExternalSyntheticLambda2
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.postalCodeValidator$lambda$4(this.f$0, str);
            }
        };
        this.stateValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel$$ExternalSyntheticLambda3
            public final boolean validate(String str) {
                return CreditCardEntryViewModel.stateValidator$lambda$5(str);
            }
        };
        this.showSecurityCode = true;
        this.isDisneyVisa = new MutableLiveData<>();
    }

    /* JADX INFO: renamed from: isUserLoggedIn, reason: from getter */
    public final boolean getIsUserLoggedIn() {
        return this.isUserLoggedIn;
    }

    public final MutableLiveData<String> getEncryptedCardNumber() {
        return this.encryptedCardNumber;
    }

    public final MutableLiveData<IssuerNameEnum> getIssuer() {
        return this.issuer;
    }

    public final MutableLiveData<Throwable> getTokenizeError() {
        return this.tokenizeError;
    }

    public final MutableLiveData<Boolean> getReadyToAdd() {
        return this.readyToAdd;
    }

    public final MutableLiveData<Boolean> getValidAddress() {
        return this.validAddress;
    }

    public final MutableLiveData<DisplayCard> getCardToSave() {
        return this.cardToSave;
    }

    public final LiveData<Address> getSelectedBillingAddress() {
        return this.selectedBillingAddress;
    }

    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    public final Validator getCreditCardValidator() {
        return this.creditCardValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean creditCardValidator$lambda$2(CreditCardEntryViewModel this$0, String it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        return Intrinsics.areEqual(new Regex("\\s").replace(it, ""), this$0.encryptedCardNumber.getValue()) || CardValidator.INSTANCE.validateCreditCardNumber(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean securityCodeValidator$lambda$3(CreditCardEntryViewModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CardValidator.INSTANCE.validateSecurityCode(str, (IssuerNameEnum) this$0.issuer.getValue());
    }

    public final Validator getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final boolean postalCodeValidator$lambda$4(CreditCardEntryViewModel this$0, String str) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CardValidator cardValidator = CardValidator.INSTANCE;
        CardDetails cardDetails = this$0.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        Address billingAddress = cardDetails.getBillingAddress();
        return cardValidator.validatePostalCode(str, billingAddress != null ? billingAddress.getCountry() : null);
    }

    public final Validator getPostalCodeValidator() {
        return this.postalCodeValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stateValidator$lambda$5(String str) {
        return CardValidator.INSTANCE.validateState(str);
    }

    public final Validator getStateValidator() {
        return this.stateValidator;
    }

    public final boolean getEditMode() {
        return this.editMode;
    }

    public final void setEditMode(boolean z) {
        this.editMode = z;
    }

    public final boolean getShowSaveCardOption() {
        return this.showSaveCardOption;
    }

    public final void setShowSaveCardOption(boolean z) {
        this.showSaveCardOption = z;
    }

    public final boolean getShowSecurityCode() {
        return this.showSecurityCode;
    }

    public final void setShowSecurityCode(boolean z) {
        this.showSecurityCode = z;
    }

    public final void setDuplicate(boolean z) {
        this.isDuplicate = z;
    }

    public final MutableLiveData<Boolean> isDisneyVisa() {
        return this.isDisneyVisa;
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

    public final void resumeListening() {
        if (this.listening) {
            return;
        }
        this.bus.register(this);
        this.listening = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Subscribe
    public final void onCardTokenized(PaymentsManager.TokenizeCreditEvent event) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(event, "event");
        CardDetails cardDetails = null;
        if (event.isSuccess()) {
            this.isDisneyVisa.setValue(Boolean.valueOf(((TokenizedCard) event.getPayload()).isDisneyVisa()));
            CardDetails cardDetails2 = this.paymentCard;
            if (cardDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails2 = null;
            }
            cardDetails2.setCardToken(((TokenizedCard) event.getPayload()).getToken());
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails3 = null;
            }
            cardDetails3.setCardProductName(((TokenizedCard) event.getPayload()).getCardProductName());
            CardDetails cardDetails4 = this.paymentCard;
            if (cardDetails4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            } else {
                cardDetails = cardDetails4;
            }
            cardDetails.setType(((TokenizedCard) event.getPayload()).getType());
            this.issuer.setValue(((TokenizedCard) event.getPayload()).getIssuer());
            this.encryptedCardNumber.setValue(((TokenizedCard) event.getPayload()).getDisplayCardNumber());
            return;
        }
        LogInstrumentation.w("Tokenize", "Failed to tokenize", event.getThrowable());
        Throwable throwable = event.getThrowable();
        UnSuccessStatusException unSuccessStatusException = throwable instanceof UnSuccessStatusException ? (UnSuccessStatusException) throwable : null;
        this.errorCodeFromBackend = String.valueOf(unSuccessStatusException != null ? Integer.valueOf(unSuccessStatusException.getStatusCode()) : null);
        this.tokenizeError.setValue(event.getThrowable());
    }

    public final void loadData(Guest guest, Content content) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(content, "content");
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void loadData(Guest guest, Content content, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(content, "content");
        loadData(guest, content);
        if (displayCard != null) {
            CardDetails cardDetails = null;
            if (displayCard.getDetails().getProfilePhone() == null) {
                CardDetails details = displayCard.getDetails();
                CardDetails cardDetails2 = this.paymentCard;
                if (cardDetails2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cardDetails2 = null;
                }
                details.setProfilePhone(cardDetails2.getProfilePhone());
            } else {
                this.phoneCountry = displayCard.getPhoneCountry();
            }
            if (displayCard.getDetails().isObtainedFromCamera() && !this.editMode) {
                CardDetails cardDetails3 = this.paymentCard;
                if (cardDetails3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cardDetails3 = null;
                }
                cardDetails3.setObtainedFromCamera(true);
                String cardholderName = displayCard.getDetails().getCardholderName();
                if (cardholderName != null) {
                    Intrinsics.checkNotNullExpressionValue(cardholderName, "cardholderName");
                    CardDetails cardDetails4 = this.paymentCard;
                    if (cardDetails4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                        cardDetails4 = null;
                    }
                    cardDetails4.setCardholderName(cardholderName);
                }
                String exprDate = displayCard.getDetails().getExprDate();
                if (exprDate != null) {
                    Intrinsics.checkNotNullExpressionValue(exprDate, "exprDate");
                    CardDetails cardDetails5 = this.paymentCard;
                    if (cardDetails5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                        cardDetails5 = null;
                    }
                    cardDetails5.setExprDate(exprDate);
                }
                String securityCode = displayCard.getDetails().getSecurityCode();
                if (securityCode != null) {
                    Intrinsics.checkNotNullExpressionValue(securityCode, "securityCode");
                    CardDetails cardDetails6 = this.paymentCard;
                    if (cardDetails6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    } else {
                        cardDetails = cardDetails6;
                    }
                    cardDetails.setSecurityCode(securityCode);
                }
                getTokenizedCard$default(this, displayCard.getDisplayNumber(), null, null, 6, null);
                return;
            }
            displayCard.getDetails().setCardDisplayNumber(displayCard.getDisplayNumber());
            displayCard.getDetails().setIssuer(displayCard.getIssuer());
            updatePaymentCard$dpay_ui_release(displayCard.getDetails());
            boolean isCardOnFile = displayCard.getIsCardOnFile();
            this.cardOnFile = isCardOnFile;
            this.replacingCardOnFile = !isCardOnFile && this.replacingCardOnFile;
            this.encryptedCardNumber.setValue(displayCard.getDisplayNumber());
            this.isDisneyVisa.setValue(Boolean.valueOf(displayCard.getIsDisneyVisa()));
            this.issuer.setValue(displayCard.getIssuer());
            CardDetails cardDetails7 = this.paymentCard;
            if (cardDetails7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            } else {
                cardDetails = cardDetails7;
            }
            cardDetails.setSecurityCode("");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final CardDetails getPaymentCard() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails != null) {
            return cardDetails;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        return null;
    }

    public final void updatePaymentCard$dpay_ui_release(CardDetails cardDetails) {
        Address addressCreateBlankAddress;
        Name name;
        Phone phone;
        Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
        Address billingAddress = cardDetails.getBillingAddress();
        if (billingAddress != null) {
            addressCreateBlankAddress = new Address(billingAddress.getPostalCode(), billingAddress.getStateProvince(), billingAddress.getAddressLine1(), billingAddress.getAddressLine2(), billingAddress.getCountry(), billingAddress.getCity());
        } else {
            addressCreateBlankAddress = createBlankAddress();
        }
        CardDetails.CardDetailsBuilder amount = new CardDetails.CardDetailsBuilder().setSaveToProfile(cardDetails.isSaveToProfile()).setObtainedFromCamera(cardDetails.isObtainedFromCamera()).setCardToken(cardDetails.getCardToken()).setSecurityCode(cardDetails.getSecurityCode()).setType(cardDetails.getType()).setExprDate(cardDetails.getExprDate()).setCardholderName(cardDetails.getCardholderName()).setBillingAddress(addressCreateBlankAddress).setAmount(cardDetails.getAmount());
        Name profileName = cardDetails.getProfileName();
        Payment payment = null;
        if (profileName != null) {
            Intrinsics.checkNotNullExpressionValue(profileName, "profileName");
            name = new Name(cardDetails.getProfileName().getFirstName(), cardDetails.getProfileName().getMiddleInitial(), cardDetails.getProfileName().getLastName());
        } else {
            name = null;
        }
        CardDetails.CardDetailsBuilder profileName2 = amount.setProfileName(name);
        Phone profilePhone = cardDetails.getProfilePhone();
        if (profilePhone != null) {
            Intrinsics.checkNotNullExpressionValue(profilePhone, "profilePhone");
            phone = new Phone(cardDetails.getProfilePhone().getCountryCode(), cardDetails.getProfilePhone().getPhoneNumber());
        } else {
            phone = null;
        }
        CardDetails.CardDetailsBuilder profileEmail = profileName2.setProfilePhone(phone).setProfileEmail(cardDetails.getProfileEmail());
        Payment scheduled = cardDetails.getScheduled();
        if (scheduled != null) {
            Intrinsics.checkNotNullExpressionValue(scheduled, "scheduled");
            payment = new Payment(cardDetails.getScheduled().getAmount(), cardDetails.getScheduled().getDate());
        }
        CardDetails cardDetailsBuild = profileEmail.setScheduled(payment).setType(cardDetails.getType()).setWalletDefault(cardDetails.isWalletDefault()).setWalletEdit(cardDetails.isWalletEdit()).setBackup(cardDetails.isBackup()).setFromChargeAccount(cardDetails.isFromChargeAccount()).setStoredCard(cardDetails.isStoredCard()).setCardProductName(cardDetails.getCardProductName()).setCardDisplayNumber(cardDetails.getCardDisplayNumber()).setIssuer(cardDetails.getIssuer()).build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "CardDetailsBuilder()\n   …                 .build()");
        this.paymentCard = cardDetailsBuild;
        this._selectedBillingAddress.setValue(addressCreateBlankAddress);
    }

    private final Address createBlankAddress() {
        return new Address("", "", "", "", "", "");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final State[] getStates(Country country) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.throwUninitializedPropertyAccessException("addrData");
        List<State> list = null.getStates().get(country.getIso2());
        State[] stateArr = list != null ? (State[]) list.toArray(new State[0]) : null;
        return stateArr == null ? new State[0] : stateArr;
    }

    public static /* synthetic */ void getTokenizedCard$default(CreditCardEntryViewModel creditCardEntryViewModel, String str, CardTypeEnum cardTypeEnum, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            cardTypeEnum = CardTypeEnum.CREDIT_CARD;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        creditCardEntryViewModel.getTokenizedCard(str, cardTypeEnum, str2);
    }

    public final void getTokenizedCard(String cardNumber, CardTypeEnum cardType, String reCapToken) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (CardValidator.INSTANCE.validateCreditCardNumber(cardNumber)) {
            this.paymentsManager.tokenizeCreditCard(cardNumber, reCapToken);
        }
    }

    /* JADX INFO: renamed from: getPaymentErrorCodeFromBackend, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final Address getBillingAddress() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        return cardDetails.getBillingAddress();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getCardHolderName() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        return cardDetails.getCardholderName();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getSecurityCode() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        return cardDetails.getSecurityCode();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getExpirationDate() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        return cardDetails.getExprDate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getPhoneNumber() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        Phone profilePhone = cardDetails.getProfilePhone();
        if (profilePhone != null) {
            return profilePhone.getPhoneNumber();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getCountryCode() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        Phone profilePhone = cardDetails.getProfilePhone();
        if (profilePhone != null) {
            return profilePhone.getCountryCode();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final List<UICountry> getCountryCodeList() throws UninitializedPropertyAccessException {
        Intrinsics.throwUninitializedPropertyAccessException("addrData");
        AddressData addressData = null;
        List<Country> countries = addressData.getCountries();
        Intrinsics.checkNotNullExpressionValue(countries, "addrData.countries");
        List<Country> list = countries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Country country : list) {
            arrayList.add(new UICountry(country.getName(), country.getIso2(), country.getPhonePrefix()));
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final boolean isSaveToProfile() throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        return cardDetails.isSaveToProfile();
    }

    /* JADX INFO: renamed from: isCardOnFile, reason: from getter */
    public final boolean getCardOnFile() {
        return this.cardOnFile;
    }

    /* JADX INFO: renamed from: isReplacingCardOnFile, reason: from getter */
    public final boolean getReplacingCardOnFile() {
        return this.replacingCardOnFile;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void doSaveToProfile(boolean save) throws UninitializedPropertyAccessException {
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        cardDetails.setSaveToProfile(save);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateSecurityCode(String securityCode) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        cardDetails.setSecurityCode(securityCode);
        checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateExpDate(String month, String year, boolean fourDigitYear) throws UninitializedPropertyAccessException {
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
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails = null;
            }
            cardDetails.setExprDate(str);
        }
        checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateAddress(Address address) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(address, "address");
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        cardDetails.setBillingAddress(address);
        this._selectedBillingAddress.setValue(address);
        checkAddressValidity();
        checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateAddressIfNeeded(Address address, Address originalAddress) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(address, "address");
        if (originalAddress != null) {
            CardDetails cardDetails = this.paymentCard;
            if (cardDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails = null;
            }
            if (!Intrinsics.areEqual(cardDetails.getBillingAddress(), originalAddress) && this.isUserLoggedIn) {
                return;
            }
        }
        updateAddress(address);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateCardHolderName(String name) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(name, "name");
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        cardDetails.setCardholderName(name);
        checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updatePhoneNumber(String phoneNumber) throws UninitializedPropertyAccessException, IOException {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        CardDetails cardDetails = this.paymentCard;
        CardDetails cardDetails2 = null;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        if (cardDetails.getProfilePhone() == null) {
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails3 = null;
            }
            cardDetails3.setProfilePhone(new Phone("", ""));
        }
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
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
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
        profilePhone.setPhoneNumber(string);
        checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateCountryCode(UICountry country) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(country, "country");
        String code = country.getCode();
        Intrinsics.checkNotNullExpressionValue(code, "country.code");
        this.phoneCountry = code;
        CardDetails cardDetails = this.paymentCard;
        CardDetails cardDetails2 = null;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        if (cardDetails.getProfilePhone() == null) {
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails3 = null;
            }
            cardDetails3.setProfilePhone(new Phone("", ""));
        }
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        } else {
            cardDetails2 = cardDetails4;
        }
        cardDetails2.getProfilePhone().setCountryCode(country.getDialCode());
        checkFormValidity$dpay_ui_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final boolean checkExpirationDate() throws UninitializedPropertyAccessException {
        if (this.paymentCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        }
        CardDetails cardDetails = this.paymentCard;
        CardDetails cardDetails2 = null;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        if (cardDetails.getExprDate() == null) {
            return false;
        }
        CardDetails cardDetails3 = this.paymentCard;
        if (cardDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails3 = null;
        }
        int length = cardDetails3.getExprDate().length();
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (length != cardValidator.getYearLength() + 2) {
            return false;
        }
        CardDetails cardDetails4 = this.paymentCard;
        if (cardDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails4 = null;
        }
        int length2 = cardDetails4.getExprDate().length();
        if (length2 == 4) {
            CardDetails cardDetails5 = this.paymentCard;
            if (cardDetails5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails5 = null;
            }
            String exprDate = cardDetails5.getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate, "paymentCard.exprDate");
            String strTake = StringsKt.take(exprDate, 2);
            CardDetails cardDetails6 = this.paymentCard;
            if (cardDetails6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            } else {
                cardDetails2 = cardDetails6;
            }
            String exprDate2 = cardDetails2.getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate2, "paymentCard.exprDate");
            return cardValidator.validateExpirationDate(strTake, StringsKt.takeLast(exprDate2, 2));
        }
        if (length2 != 6) {
            return false;
        }
        CardDetails cardDetails7 = this.paymentCard;
        if (cardDetails7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails7 = null;
        }
        String exprDate3 = cardDetails7.getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate3, "paymentCard.exprDate");
        String strTake2 = StringsKt.take(exprDate3, 2);
        CardDetails cardDetails8 = this.paymentCard;
        if (cardDetails8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        } else {
            cardDetails2 = cardDetails8;
        }
        String exprDate4 = cardDetails2.getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate4, "paymentCard.exprDate");
        return cardValidator.validateExpirationDate(strTake2, StringsKt.takeLast(exprDate4, 4));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public final DisplayCard makeDisplayCard$dpay_ui_release() throws UninitializedPropertyAccessException {
        CardDetails cardDetails;
        CardDetails cardDetails2;
        CardDetails cardDetails3 = this.paymentCard;
        if (cardDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails3 = null;
        }
        if (cardDetails3.getBillingAddress().getAddressLine2() != null) {
            CardDetails cardDetails4 = this.paymentCard;
            if (cardDetails4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails4 = null;
            }
            String addressLine2 = cardDetails4.getBillingAddress().getAddressLine2();
            Intrinsics.checkNotNullExpressionValue(addressLine2, "paymentCard.billingAddress.addressLine2");
            if (StringsKt.isBlank(addressLine2)) {
                cardDetails2 = this.paymentCard;
                if (cardDetails2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cardDetails2 = null;
                }
                cardDetails2.getBillingAddress().setAddressLine2(null);
            } else {
                CardDetails cardDetails5 = this.paymentCard;
                if (cardDetails5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cardDetails5 = null;
                }
                String addressLine3 = cardDetails5.getBillingAddress().getAddressLine2();
                Intrinsics.checkNotNullExpressionValue(addressLine3, "paymentCard.billingAddress.addressLine2");
                if (addressLine3.length() == 0) {
                    cardDetails2 = this.paymentCard;
                    if (cardDetails2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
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
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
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
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        } else {
            cardDetails = cardDetails7;
        }
        Boolean bool = (Boolean) this.isDisneyVisa.getValue();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return new DisplayCard(str3, issuerNameEnum, cardDetails, bool.booleanValue(), this.cardOnFile, false, this.phoneCountry, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 65440, null);
    }

    public final void saveCard() {
        this.cardToSave.setValue(makeDisplayCard$dpay_ui_release());
    }

    public final void removeCard() {
        this.editMode = false;
        this.encryptedCardNumber.setValue((Object) null);
        this.issuer.setValue((Object) null);
        this.cardToSave.setValue((Object) null);
        this.cardOnFile = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final Country[] getCountryList() throws UninitializedPropertyAccessException {
        Intrinsics.throwUninitializedPropertyAccessException("addrData");
        AddressData addressData = null;
        List<Country> countries = addressData.getCountries();
        Intrinsics.checkNotNullExpressionValue(countries, "addrData.countries");
        return (Country[]) countries.toArray(new Country[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void checkAddressValidity() throws UninitializedPropertyAccessException {
        MutableLiveData<Boolean> mutableLiveData = this.validAddress;
        CardDetails cardDetails = this.paymentCard;
        if (cardDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails = null;
        }
        mutableLiveData.setValue(Boolean.valueOf(isValidAddress(cardDetails.getBillingAddress())));
    }

    public final boolean isValidAddress(Address address) {
        return CardValidator.INSTANCE.validateAddress(address);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    public final void checkFormValidity$dpay_ui_release() throws UninitializedPropertyAccessException {
        boolean zValidateSecurityCode;
        boolean zValidateIssuer;
        boolean z;
        if (this.showSecurityCode) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            CardDetails cardDetails = this.paymentCard;
            if (cardDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails = null;
            }
            zValidateSecurityCode = cardValidator.validateSecurityCode(cardDetails.getSecurityCode(), (IssuerNameEnum) this.issuer.getValue());
        } else {
            zValidateSecurityCode = true;
        }
        if (Intrinsics.areEqual(this.isDisneyVisa.getValue(), Boolean.TRUE)) {
            zValidateIssuer = CardValidator.INSTANCE.validateIssuer("dvis");
        } else {
            zValidateIssuer = CardValidator.INSTANCE.validateIssuer((IssuerNameEnum) this.issuer.getValue());
        }
        MutableLiveData<Boolean> mutableLiveData = this.readyToAdd;
        CardDetails cardDetails2 = this.paymentCard;
        if (cardDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cardDetails2 = null;
        }
        String cardToken = cardDetails2.getCardToken();
        if (cardToken != null && !StringsKt.isBlank(cardToken) && zValidateIssuer) {
            CardValidator cardValidator2 = CardValidator.INSTANCE;
            CardDetails cardDetails3 = this.paymentCard;
            if (cardDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cardDetails3 = null;
            }
            if (cardValidator2.validateCardHolderName(cardDetails3.getCardholderName())) {
                CardDetails cardDetails4 = this.paymentCard;
                if (cardDetails4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cardDetails4 = null;
                }
                if (cardValidator2.validateAddress(cardDetails4.getBillingAddress())) {
                    CardDetails cardDetails5 = this.paymentCard;
                    if (cardDetails5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                        cardDetails5 = null;
                    }
                    if (cardValidator2.validateMonth(cardDetails5.getExprDate()) && zValidateSecurityCode) {
                        CardDetails cardDetails6 = this.paymentCard;
                        if (cardDetails6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                            cardDetails6 = null;
                        }
                        Phone profilePhone = cardDetails6.getProfilePhone();
                        z = cardValidator2.validatePhone(profilePhone != null ? profilePhone.getPhoneNumber() : null, Intrinsics.areEqual(this.phoneCountry, Locale.US.getCountry()) || Intrinsics.areEqual(this.phoneCountry, Locale.CANADA.getCountry())) && checkExpirationDate() && !this.isDuplicate;
                    }
                }
            }
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }
}
