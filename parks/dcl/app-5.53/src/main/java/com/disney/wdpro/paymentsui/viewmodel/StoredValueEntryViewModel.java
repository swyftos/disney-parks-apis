package com.disney.wdpro.paymentsui.viewmodel;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.Event;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StoredValueEntryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\b\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010&\u001a\u0004\b)\u0010\b\"\u0004\b*\u0010(R\"\u0010+\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010(R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00106\u001a\b\u0012\u0004\u0012\u0002050.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104R\"\u00109\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b9\u0010&\u001a\u0004\b:\u0010\b\"\u0004\b;\u0010(R\"\u0010<\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u000e\"\u0004\b?\u0010\fR\"\u0010@\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b@\u0010=\u001a\u0004\bA\u0010\u000e\"\u0004\bB\u0010\fR\"\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010&\u001a\u0004\bD\u0010\b\"\u0004\bE\u0010(R(\u0010G\u001a\b\u0012\u0004\u0012\u00020F0.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00100\u001a\u0004\bH\u00102\"\u0004\bI\u00104R(\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u00100\u001a\u0004\bK\u00102\"\u0004\bL\u00104R(\u0010M\u001a\b\u0012\u0004\u0012\u00020F0.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u00100\u001a\u0004\bN\u00102\"\u0004\bO\u00104R(\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u00100\u001a\u0004\bQ\u00102\"\u0004\bR\u00104R\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00060.8\u0006¢\u0006\f\n\u0004\bS\u00100\u001a\u0004\bS\u00102R\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060.8\u0006¢\u0006\f\n\u0004\bT\u00100\u001a\u0004\bU\u00102R#\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120V0.8\u0006¢\u0006\f\n\u0004\bW\u00100\u001a\u0004\bX\u00102R0\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020Z\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "loadCardData", "", "checkFormValidity", "()Z", "", "securityCode", "updateSecurityCode", "(Ljava/lang/String;)V", "getSecurityCode", "()Ljava/lang/String;", "getToken", "", "amount", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getCardForDisplay$dpay_ui_release", "(D)Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getCardForDisplay", "saveCard", "readyToSave", "getPaymentErrorCodeFromBackend", "clearDisplayCard", "displayCard", "displaySecCode", "setCardToEdit", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/Boolean;)V", "Landroid/app/Activity;", "hostedAct", "Landroid/app/Activity;", "getHostedAct", "()Landroid/app/Activity;", "setHostedAct", "(Landroid/app/Activity;)V", "isEditMode", "Z", "setEditMode", "(Z)V", "isDuplicate", "setDuplicate", "touched", "getTouched", "setTouched", "Landroidx/lifecycle/MutableLiveData;", "encryptedCardNumber", "Landroidx/lifecycle/MutableLiveData;", "getEncryptedCardNumber", "()Landroidx/lifecycle/MutableLiveData;", "setEncryptedCardNumber", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "getIssuer", "setIssuer", "listening", "getListening", "setListening", "errorCodeFromBackend", "Ljava/lang/String;", "getErrorCodeFromBackend", "setErrorCodeFromBackend", "iconUrl", "getIconUrl", "setIconUrl", "securityCodeNeeded", "getSecurityCodeNeeded", "setSecurityCodeNeeded", "", "tokenizeError", "getTokenizeError", "setTokenizeError", "appliedCardBalance", "getAppliedCardBalance", "setAppliedCardBalance", "cardBalanceError", "getCardBalanceError", "setCardBalanceError", "shouldLockRadios", "getShouldLockRadios", "setShouldLockRadios", "isLoading", "readyToAdd", "getReadyToAdd", "Lcom/disney/wdpro/paymentsui/utils/Event;", "cardToSave", "getCardToSave", "", "Lcom/disney/wdpro/payments/models/StoredCardBalance;", "errorCard", "Ljava/util/Map$Entry;", "getErrorCard", "()Ljava/util/Map$Entry;", "setErrorCard", "(Ljava/util/Map$Entry;)V", "Lcom/disney/wdpro/payments/models/CardDetails;", "paymentCard", "Lcom/disney/wdpro/payments/models/CardDetails;", "getPaymentCard", "()Lcom/disney/wdpro/payments/models/CardDetails;", "setPaymentCard", "(Lcom/disney/wdpro/payments/models/CardDetails;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class StoredValueEntryViewModel extends ViewModel {
    private final MutableLiveData<Event<DisplayCard>> cardToSave;
    private Map.Entry<String, StoredCardBalance> errorCard;
    private Activity hostedAct;
    public String iconUrl;
    private boolean isDuplicate;
    private boolean isEditMode;
    private final MutableLiveData<Boolean> isLoading;
    private boolean listening;
    private CardDetails paymentCard;
    private final MutableLiveData<Boolean> readyToAdd;
    private boolean touched;
    private MutableLiveData<String> encryptedCardNumber = new MutableLiveData<>();
    private MutableLiveData<IssuerNameEnum> issuer = new MutableLiveData<>();
    private String errorCodeFromBackend = "500";
    private boolean securityCodeNeeded = true;
    private MutableLiveData<Throwable> tokenizeError = new MutableLiveData<>();
    private MutableLiveData<DisplayCard> appliedCardBalance = new MutableLiveData<>();
    private MutableLiveData<Throwable> cardBalanceError = new MutableLiveData<>();
    private MutableLiveData<Boolean> shouldLockRadios = new MutableLiveData<>();

    public StoredValueEntryViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.isLoading = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.readyToAdd = mutableLiveData2;
        this.cardToSave = new MutableLiveData<>();
        CardDetails cardDetailsBuild = new CardDetails.CardDetailsBuilder().build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "CardDetailsBuilder().build()");
        this.paymentCard = cardDetailsBuild;
    }

    public final void setHostedAct(Activity activity) {
        this.hostedAct = activity;
    }

    /* JADX INFO: renamed from: isEditMode, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    /* JADX INFO: renamed from: isDuplicate, reason: from getter */
    public final boolean getIsDuplicate() {
        return this.isDuplicate;
    }

    public final void setDuplicate(boolean z) {
        this.isDuplicate = z;
    }

    public final void setTouched(boolean z) {
        this.touched = z;
    }

    public final MutableLiveData<String> getEncryptedCardNumber() {
        return this.encryptedCardNumber;
    }

    public final MutableLiveData<IssuerNameEnum> getIssuer() {
        return this.issuer;
    }

    protected final boolean getListening() {
        return this.listening;
    }

    protected final void setListening(boolean z) {
        this.listening = z;
    }

    protected final void setErrorCodeFromBackend(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorCodeFromBackend = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getIconUrl() throws UninitializedPropertyAccessException {
        String str = this.iconUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconUrl");
        return null;
    }

    public final void setIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final boolean getSecurityCodeNeeded() {
        return this.securityCodeNeeded;
    }

    public final void setSecurityCodeNeeded(boolean z) {
        this.securityCodeNeeded = z;
    }

    public final MutableLiveData<Throwable> getTokenizeError() {
        return this.tokenizeError;
    }

    public final MutableLiveData<DisplayCard> getAppliedCardBalance() {
        return this.appliedCardBalance;
    }

    public final MutableLiveData<Throwable> getCardBalanceError() {
        return this.cardBalanceError;
    }

    public final MutableLiveData<Boolean> getShouldLockRadios() {
        return this.shouldLockRadios;
    }

    public final MutableLiveData<Boolean> isLoading() {
        return this.isLoading;
    }

    public final MutableLiveData<Boolean> getReadyToAdd() {
        return this.readyToAdd;
    }

    public final MutableLiveData<Event<DisplayCard>> getCardToSave() {
        return this.cardToSave;
    }

    public final Map.Entry<String, StoredCardBalance> getErrorCard() {
        return this.errorCard;
    }

    public final void setErrorCard(Map.Entry<String, StoredCardBalance> entry) {
        this.errorCard = entry;
    }

    protected final CardDetails getPaymentCard() {
        return this.paymentCard;
    }

    public final void updateSecurityCode(String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        this.paymentCard.setSecurityCode(securityCode);
        checkFormValidity();
    }

    public final String getSecurityCode() {
        return this.paymentCard.getSecurityCode();
    }

    public final String getToken() {
        return this.paymentCard.getCardToken();
    }

    private final void loadCardData() {
        CardDetails cardDetailsBuild = new CardDetails.CardDetailsBuilder().build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "cardBuilder.build()");
        this.paymentCard = cardDetailsBuild;
    }

    public final DisplayCard getCardForDisplay$dpay_ui_release(double amount) {
        String str = (String) this.encryptedCardNumber.getValue();
        if (str == null) {
            str = "";
        }
        IssuerNameEnum issuerNameEnum = (IssuerNameEnum) this.issuer.getValue();
        CardDetails cardDetails = this.paymentCard;
        String country = Locale.US.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "US.country");
        return new DisplayCard(str, issuerNameEnum, cardDetails, false, false, false, country, null, amount, 0.0d, 0L, null, false, this.touched, false, false, 56320, null);
    }

    public final void saveCard() {
        DisplayCard displayCard;
        if (!readyToSave() || (displayCard = (DisplayCard) this.appliedCardBalance.getValue()) == null) {
            return;
        }
        this.cardToSave.setValue(new Event(displayCard));
    }

    public final boolean readyToSave() {
        return this.appliedCardBalance.getValue() != null && checkFormValidity();
    }

    /* JADX INFO: renamed from: getPaymentErrorCodeFromBackend, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    public final void clearDisplayCard() {
        this.encryptedCardNumber.setValue((Object) null);
        this.issuer.setValue((Object) null);
        this.tokenizeError.setValue((Object) null);
        this.appliedCardBalance.setValue((Object) null);
        this.cardBalanceError.setValue((Object) null);
        this.shouldLockRadios.setValue((Object) null);
        this.isEditMode = false;
        loadCardData();
    }

    public final void setCardToEdit(DisplayCard displayCard, Boolean displaySecCode) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.isEditMode = true;
        this.securityCodeNeeded = displaySecCode != null ? displaySecCode.booleanValue() : true;
        this.appliedCardBalance.setValue(displayCard);
        this.paymentCard = displayCard.getDetails();
        checkFormValidity();
    }

    private final boolean checkFormValidity() {
        String cardToken;
        boolean z;
        String securityCode;
        boolean z2 = false;
        if (((DisplayCard) this.appliedCardBalance.getValue()) != null && (cardToken = this.paymentCard.getCardToken()) != null && !StringsKt.isBlank(cardToken) && ((!(z = this.securityCodeNeeded) || ((z && (securityCode = this.paymentCard.getSecurityCode()) != null && !StringsKt.isBlank(securityCode)) || this.paymentCard.isStoredCard())) && !this.isDuplicate)) {
            z2 = true;
        }
        this.readyToAdd.postValue(Boolean.valueOf(z2));
        return z2;
    }
}
