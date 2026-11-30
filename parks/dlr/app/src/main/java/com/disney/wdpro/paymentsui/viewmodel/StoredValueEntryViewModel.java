package com.disney.wdpro.paymentsui.viewmodel;

import android.app.Activity;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.Event;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0010J\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0003J\u001f\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bR$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b.\u0010\b\"\u0004\b0\u0010\u0014R\"\u00101\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010/\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010\u0014R\"\u00103\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010/\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\u0014R(\u00107\u001a\b\u0012\u0004\u0012\u00020\t068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010>\u001a\b\u0012\u0004\u0012\u00020=068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R\"\u0010A\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010/\u001a\u0004\bB\u0010\b\"\u0004\bC\u0010\u0014R\"\u0010D\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\u0010\"\u0004\bG\u0010\fR\"\u0010H\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010E\u001a\u0004\bI\u0010\u0010\"\u0004\bJ\u0010\fR\"\u0010K\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010/\u001a\u0004\bL\u0010\b\"\u0004\bM\u0010\u0014R(\u0010O\u001a\b\u0012\u0004\u0012\u00020N068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00108\u001a\u0004\bP\u0010:\"\u0004\bQ\u0010<R(\u0010R\u001a\b\u0012\u0004\u0012\u00020\u0018068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u00108\u001a\u0004\bS\u0010:\"\u0004\bT\u0010<R(\u0010U\u001a\b\u0012\u0004\u0012\u00020N068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u00108\u001a\u0004\bV\u0010:\"\u0004\bW\u0010<R(\u0010X\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u00108\u001a\u0004\bY\u0010:\"\u0004\bZ\u0010<R(\u0010[\u001a\b\u0012\u0004\u0012\u00020N068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u00108\u001a\u0004\b\\\u0010:\"\u0004\b]\u0010<R(\u0010^\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u00108\u001a\u0004\b_\u0010:\"\u0004\b`\u0010<R\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0006¢\u0006\f\n\u0004\ba\u00108\u001a\u0004\ba\u0010:R\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0006¢\u0006\f\n\u0004\bb\u00108\u001a\u0004\bc\u0010:R#\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180d068\u0006¢\u0006\f\n\u0004\be\u00108\u001a\u0004\bf\u0010:R0\u0010i\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020h\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u00108R\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00060p8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{¨\u0006|"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "loadCardData", "", "checkFormValidity", "()Z", "", "securityCode", "updateSecurityCode", "(Ljava/lang/String;)V", "nickname", "updateNickname", "getNickname", "()Ljava/lang/String;", "getSecurityCode", "valid", "setNicknameValid", "(Z)V", "getToken", "", "amount", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getCardForDisplay$dpay_ui_release", "(D)Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getCardForDisplay", "saveCard", "readyToSave", "getPaymentErrorCodeFromBackend", "clearDisplayCard", "displayCard", "displaySecCode", "setCardToEdit", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/Boolean;)V", "updateSaveButtonStatus", "disableSaveButton", "isNicknameValid", "Landroid/app/Activity;", "hostedAct", "Landroid/app/Activity;", "getHostedAct", "()Landroid/app/Activity;", "setHostedAct", "(Landroid/app/Activity;)V", "isEditMode", "Z", "setEditMode", "isDuplicate", "setDuplicate", "touched", "getTouched", "setTouched", "Landroidx/lifecycle/r0;", "encryptedCardNumber", "Landroidx/lifecycle/r0;", "getEncryptedCardNumber", "()Landroidx/lifecycle/r0;", "setEncryptedCardNumber", "(Landroidx/lifecycle/r0;)V", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "getIssuer", "setIssuer", "listening", "getListening", "setListening", "errorCodeFromBackend", "Ljava/lang/String;", "getErrorCodeFromBackend", "setErrorCodeFromBackend", "iconUrl", "getIconUrl", "setIconUrl", "securityCodeNeeded", "getSecurityCodeNeeded", "setSecurityCodeNeeded", "", "tokenizeError", "getTokenizeError", "setTokenizeError", "appliedCardBalance", "getAppliedCardBalance", "setAppliedCardBalance", "cardBalanceError", "getCardBalanceError", "setCardBalanceError", "wordFilterCheck", "getWordFilterCheck", "setWordFilterCheck", "wordFilterError", "getWordFilterError", "setWordFilterError", "shouldLockRadios", "getShouldLockRadios", "setShouldLockRadios", "isLoading", "readyToAdd", "getReadyToAdd", "Lcom/disney/wdpro/paymentsui/utils/Event;", "cardToSave", "getCardToSave", "", "Lcom/disney/wdpro/payments/models/StoredCardBalance;", "errorCard", "Ljava/util/Map$Entry;", "getErrorCard", "()Ljava/util/Map$Entry;", "setErrorCard", "(Ljava/util/Map$Entry;)V", "_saveButtonEnabled", "Landroidx/lifecycle/m0;", "saveButtonEnabled", "Landroidx/lifecycle/m0;", "getSaveButtonEnabled", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/payments/models/CardDetails;", PaymentsConstants.EXTRA_PAY_WITH_CARD, "Lcom/disney/wdpro/payments/models/CardDetails;", "getPaymentCard", "()Lcom/disney/wdpro/payments/models/CardDetails;", "setPaymentCard", "(Lcom/disney/wdpro/payments/models/CardDetails;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public abstract class StoredValueEntryViewModel extends r1 {

    @NotNull
    private final r0<Boolean> _saveButtonEnabled;

    @NotNull
    private final r0<Event<DisplayCard>> cardToSave;

    @Nullable
    private Map.Entry<String, StoredCardBalance> errorCard;

    @Nullable
    private Activity hostedAct;
    public String iconUrl;
    private boolean isDuplicate;
    private boolean isEditMode;

    @NotNull
    private final r0<Boolean> isLoading;
    private boolean listening;

    @NotNull
    private CardDetails paymentCard;

    @NotNull
    private final r0<Boolean> readyToAdd;

    @NotNull
    private final m0<Boolean> saveButtonEnabled;
    private boolean touched;

    @NotNull
    private r0<String> encryptedCardNumber = new r0<>();

    @NotNull
    private r0<IssuerNameEnum> issuer = new r0<>();

    @NotNull
    private String errorCodeFromBackend = PaymentsAnalyticsEventKt.E500;
    private boolean securityCodeNeeded = true;

    @NotNull
    private r0<Throwable> tokenizeError = new r0<>();

    @NotNull
    private r0<DisplayCard> appliedCardBalance = new r0<>();

    @NotNull
    private r0<Throwable> cardBalanceError = new r0<>();

    @NotNull
    private r0<Boolean> wordFilterCheck = new r0<>();

    @NotNull
    private r0<Throwable> wordFilterError = new r0<>();

    @NotNull
    private r0<Boolean> shouldLockRadios = new r0<>();

    public StoredValueEntryViewModel() {
        r0<Boolean> r0Var = new r0<>();
        Boolean bool = Boolean.FALSE;
        r0Var.setValue(bool);
        this.isLoading = r0Var;
        r0<Boolean> r0Var2 = new r0<>();
        r0Var2.setValue(bool);
        this.readyToAdd = r0Var2;
        this.cardToSave = new r0<>();
        r0<Boolean> r0Var3 = new r0<>();
        this._saveButtonEnabled = r0Var3;
        this.saveButtonEnabled = r0Var3;
        CardDetails cardDetailsBuild = new CardDetails.CardDetailsBuilder().build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "build(...)");
        this.paymentCard = cardDetailsBuild;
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

    private final void loadCardData() {
        CardDetails cardDetailsBuild = new CardDetails.CardDetailsBuilder().build();
        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "build(...)");
        this.paymentCard = cardDetailsBuild;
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

    public final void disableSaveButton() {
        this._saveButtonEnabled.setValue(Boolean.FALSE);
    }

    @NotNull
    public final r0<DisplayCard> getAppliedCardBalance() {
        return this.appliedCardBalance;
    }

    @NotNull
    public final r0<Throwable> getCardBalanceError() {
        return this.cardBalanceError;
    }

    @NotNull
    public final DisplayCard getCardForDisplay$dpay_ui_release(double amount) {
        String str = (String) this.encryptedCardNumber.getValue();
        if (str == null) {
            str = "";
        }
        IssuerNameEnum issuerNameEnum = (IssuerNameEnum) this.issuer.getValue();
        CardDetails cardDetails = this.paymentCard;
        String country = Locale.US.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        return new DisplayCard(str, issuerNameEnum, cardDetails, false, false, false, country, null, amount, 0.0d, 0L, null, false, this.touched, false, false, 0.0d, false, false, false, false, 2087936, null);
    }

    @NotNull
    public final r0<Event<DisplayCard>> getCardToSave() {
        return this.cardToSave;
    }

    @NotNull
    public final r0<String> getEncryptedCardNumber() {
        return this.encryptedCardNumber;
    }

    @Nullable
    public final Map.Entry<String, StoredCardBalance> getErrorCard() {
        return this.errorCard;
    }

    @NotNull
    protected final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    @Nullable
    public final Activity getHostedAct() {
        return this.hostedAct;
    }

    @NotNull
    public final String getIconUrl() {
        String str = this.iconUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconUrl");
        return null;
    }

    @NotNull
    public final r0<IssuerNameEnum> getIssuer() {
        return this.issuer;
    }

    protected final boolean getListening() {
        return this.listening;
    }

    @Nullable
    public final String getNickname() {
        return this.paymentCard.getNickname();
    }

    @NotNull
    protected final CardDetails getPaymentCard() {
        return this.paymentCard;
    }

    @NotNull
    public final String getPaymentErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    @NotNull
    public final r0<Boolean> getReadyToAdd() {
        return this.readyToAdd;
    }

    @NotNull
    public final m0<Boolean> getSaveButtonEnabled() {
        return this.saveButtonEnabled;
    }

    @Nullable
    public final String getSecurityCode() {
        return this.paymentCard.getSecurityCode();
    }

    public final boolean getSecurityCodeNeeded() {
        return this.securityCodeNeeded;
    }

    @NotNull
    public final r0<Boolean> getShouldLockRadios() {
        return this.shouldLockRadios;
    }

    @Nullable
    public final String getToken() {
        return this.paymentCard.getCardToken();
    }

    @NotNull
    public final r0<Throwable> getTokenizeError() {
        return this.tokenizeError;
    }

    public final boolean getTouched() {
        return this.touched;
    }

    @NotNull
    public final r0<Boolean> getWordFilterCheck() {
        return this.wordFilterCheck;
    }

    @NotNull
    public final r0<Throwable> getWordFilterError() {
        return this.wordFilterError;
    }

    /* JADX INFO: renamed from: isDuplicate, reason: from getter */
    public final boolean getIsDuplicate() {
        return this.isDuplicate;
    }

    /* JADX INFO: renamed from: isEditMode, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    @NotNull
    public final r0<Boolean> isLoading() {
        return this.isLoading;
    }

    public final boolean isNicknameValid() {
        Boolean nicknameValid = this.paymentCard.getNicknameValid();
        Intrinsics.checkNotNullExpressionValue(nicknameValid, "getNicknameValid(...)");
        return nicknameValid.booleanValue();
    }

    public final boolean readyToSave() {
        return this.appliedCardBalance.getValue() != null && checkFormValidity();
    }

    public final void saveCard() {
        DisplayCard displayCard;
        if (!readyToSave() || (displayCard = (DisplayCard) this.appliedCardBalance.getValue()) == null) {
            return;
        }
        this.cardToSave.setValue(new Event(displayCard));
    }

    public final void setAppliedCardBalance(@NotNull r0<DisplayCard> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.appliedCardBalance = r0Var;
    }

    public final void setCardBalanceError(@NotNull r0<Throwable> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.cardBalanceError = r0Var;
    }

    public final void setCardToEdit(@NotNull DisplayCard displayCard, @Nullable Boolean displaySecCode) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.isEditMode = true;
        this.securityCodeNeeded = displaySecCode != null ? displaySecCode.booleanValue() : true;
        this.appliedCardBalance.setValue(displayCard);
        this.paymentCard = displayCard.getDetails();
        checkFormValidity();
    }

    public final void setDuplicate(boolean z) {
        this.isDuplicate = z;
    }

    public final void setEditMode(boolean z) {
        this.isEditMode = z;
    }

    public final void setEncryptedCardNumber(@NotNull r0<String> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.encryptedCardNumber = r0Var;
    }

    public final void setErrorCard(@Nullable Map.Entry<String, StoredCardBalance> entry) {
        this.errorCard = entry;
    }

    protected final void setErrorCodeFromBackend(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorCodeFromBackend = str;
    }

    public final void setHostedAct(@Nullable Activity activity) {
        this.hostedAct = activity;
    }

    public final void setIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setIssuer(@NotNull r0<IssuerNameEnum> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.issuer = r0Var;
    }

    protected final void setListening(boolean z) {
        this.listening = z;
    }

    public final void setNicknameValid(boolean valid) {
        this.paymentCard.setNicknameValid(Boolean.valueOf(valid));
    }

    protected final void setPaymentCard(@NotNull CardDetails cardDetails) {
        Intrinsics.checkNotNullParameter(cardDetails, "<set-?>");
        this.paymentCard = cardDetails;
    }

    public final void setSecurityCodeNeeded(boolean z) {
        this.securityCodeNeeded = z;
    }

    public final void setShouldLockRadios(@NotNull r0<Boolean> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.shouldLockRadios = r0Var;
    }

    public final void setTokenizeError(@NotNull r0<Throwable> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.tokenizeError = r0Var;
    }

    public final void setTouched(boolean z) {
        this.touched = z;
    }

    public final void setWordFilterCheck(@NotNull r0<Boolean> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.wordFilterCheck = r0Var;
    }

    public final void setWordFilterError(@NotNull r0<Throwable> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.wordFilterError = r0Var;
    }

    public final void updateNickname(@NotNull String nickname) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.paymentCard.setNickname(nickname);
    }

    public final void updateSaveButtonStatus() {
        this._saveButtonEnabled.setValue(Boolean.valueOf(readyToSave()));
    }

    public final void updateSecurityCode(@NotNull String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        this.paymentCard.setSecurityCode(securityCode);
        checkFormValidity();
    }
}
