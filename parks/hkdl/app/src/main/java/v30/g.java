package v30;

import android.app.Activity;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.payments.models.o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r30.DisplayCard;
import t30.y;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0010J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0010J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0003R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010\u0014R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010)\u001a\u0004\b)\u0010\b\"\u0004\b-\u0010\u0014R\"\u0010.\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\u0014R(\u00102\u001a\b\u0012\u0004\u0012\u00020\t018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u00109\u001a\b\u0012\u0004\u0012\u000208018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\"\u0010<\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010)\u001a\u0004\b=\u0010\b\"\u0004\b>\u0010\u0014R\"\u0010?\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\fR\"\u0010C\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bC\u0010@\u001a\u0004\bD\u0010\u0010\"\u0004\bE\u0010\fR\"\u0010F\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010)\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010\u0014R(\u0010J\u001a\b\u0012\u0004\u0012\u00020I018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u00103\u001a\u0004\bK\u00105\"\u0004\bL\u00107R(\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001a018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u00103\u001a\u0004\bN\u00105\"\u0004\bO\u00107R(\u0010P\u001a\b\u0012\u0004\u0012\u00020I018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u00103\u001a\u0004\bQ\u00105\"\u0004\bR\u00107R(\u0010S\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00103\u001a\u0004\bT\u00105\"\u0004\bU\u00107R(\u0010V\u001a\b\u0012\u0004\u0012\u00020I018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00103\u001a\u0004\bW\u00105\"\u0004\bX\u00107R(\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00103\u001a\u0004\bZ\u00105\"\u0004\b[\u00107R\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0006¢\u0006\f\n\u0004\b\\\u00103\u001a\u0004\b]\u00105R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0006¢\u0006\f\n\u0004\b^\u00103\u001a\u0004\b_\u00105R#\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0`018\u0006¢\u0006\f\n\u0004\ba\u00103\u001a\u0004\bb\u00105R0\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020d\u0018\u00010c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u0006018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u00103R\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00060l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\"\u0010r\u001a\u00020q8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010w¨\u0006x"}, d2 = {"Lv30/g;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "c0", "", "E", "()Z", "", "securityCode", "p0", "(Ljava/lang/String;)V", "nickname", "n0", "O", "()Ljava/lang/String;", "T", "valid", "k0", "(Z)V", "V", "e0", "d0", "Q", "F", "Lr30/b;", "displayCard", "displaySecCode", "f0", "(Lr30/b;Ljava/lang/Boolean;)V", "o0", "G", "Landroid/app/Activity;", "hostedAct", "Landroid/app/Activity;", "getHostedAct", "()Landroid/app/Activity;", "h0", "(Landroid/app/Activity;)V", "isEditMode", "Z", "a0", "setEditMode", "isDuplicate", "g0", "touched", "getTouched", "m0", "Landroidx/lifecycle/r0;", "encryptedCardNumber", "Landroidx/lifecycle/r0;", "K", "()Landroidx/lifecycle/r0;", "setEncryptedCardNumber", "(Landroidx/lifecycle/r0;)V", "Lg30/b;", "issuer", "getIssuer", "setIssuer", "listening", "N", "j0", "errorCodeFromBackend", "Ljava/lang/String;", "getErrorCodeFromBackend", "setErrorCodeFromBackend", "iconUrl", "M", "i0", "securityCodeNeeded", "getSecurityCodeNeeded", "l0", "", "tokenizeError", "W", "setTokenizeError", "appliedCardBalance", "H", "setAppliedCardBalance", "cardBalanceError", "I", "setCardBalanceError", "wordFilterCheck", "X", "setWordFilterCheck", "wordFilterError", "Y", "setWordFilterError", "shouldLockRadios", "U", "setShouldLockRadios", "isLoading", "b0", "readyToAdd", "R", "Lt30/y;", "cardToSave", "J", "", "Lcom/disney/wdpro/payments/models/o;", "errorCard", "Ljava/util/Map$Entry;", "L", "()Ljava/util/Map$Entry;", "setErrorCard", "(Ljava/util/Map$Entry;)V", "_saveButtonEnabled", "Landroidx/lifecycle/m0;", "saveButtonEnabled", "Landroidx/lifecycle/m0;", "S", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/payments/models/c;", "paymentCard", "Lcom/disney/wdpro/payments/models/c;", "P", "()Lcom/disney/wdpro/payments/models/c;", "setPaymentCard", "(Lcom/disney/wdpro/payments/models/c;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public abstract class g extends r1 {
    private final r0<Boolean> _saveButtonEnabled;
    private final r0<y<DisplayCard>> cardToSave;
    private Map.Entry<String, o> errorCard;
    private Activity hostedAct;
    public String iconUrl;
    private boolean isDuplicate;
    private boolean isEditMode;
    private final r0<Boolean> isLoading;
    private boolean listening;
    private com.disney.wdpro.payments.models.c paymentCard;
    private final r0<Boolean> readyToAdd;
    private final m0<Boolean> saveButtonEnabled;
    private boolean touched;
    private r0<String> encryptedCardNumber = new r0<>();
    private r0<g30.b> issuer = new r0<>();
    private String errorCodeFromBackend = "500";
    private boolean securityCodeNeeded = true;
    private r0<Throwable> tokenizeError = new r0<>();
    private r0<DisplayCard> appliedCardBalance = new r0<>();
    private r0<Throwable> cardBalanceError = new r0<>();
    private r0<Boolean> wordFilterCheck = new r0<>();
    private r0<Throwable> wordFilterError = new r0<>();
    private r0<Boolean> shouldLockRadios = new r0<>();

    public g() {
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
        com.disney.wdpro.payments.models.c cVarA = new com.disney.wdpro.payments.models.c.a().a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        this.paymentCard = cVarA;
    }

    private final boolean E() {
        String strO;
        boolean z;
        String strX;
        boolean z2 = false;
        if (((DisplayCard) this.appliedCardBalance.getValue()) != null && (strO = this.paymentCard.o()) != null && !StringsKt.isBlank(strO) && ((!(z = this.securityCodeNeeded) || ((z && (strX = this.paymentCard.x()) != null && !StringsKt.isBlank(strX)) || this.paymentCard.C())) && !this.isDuplicate)) {
            z2 = true;
        }
        this.readyToAdd.postValue(Boolean.valueOf(z2));
        return z2;
    }

    private final void c0() {
        com.disney.wdpro.payments.models.c cVarA = new com.disney.wdpro.payments.models.c.a().a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        this.paymentCard = cVarA;
    }

    public final void F() {
        this.encryptedCardNumber.setValue((Object) null);
        this.issuer.setValue((Object) null);
        this.tokenizeError.setValue((Object) null);
        this.appliedCardBalance.setValue((Object) null);
        this.cardBalanceError.setValue((Object) null);
        this.shouldLockRadios.setValue((Object) null);
        this.isEditMode = false;
        c0();
    }

    public final void G() {
        this._saveButtonEnabled.setValue(Boolean.FALSE);
    }

    public final r0<DisplayCard> H() {
        return this.appliedCardBalance;
    }

    public final r0<Throwable> I() {
        return this.cardBalanceError;
    }

    public final r0<y<DisplayCard>> J() {
        return this.cardToSave;
    }

    public final r0<String> K() {
        return this.encryptedCardNumber;
    }

    public final Map.Entry<String, o> L() {
        return this.errorCard;
    }

    public final String M() {
        String str = this.iconUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconUrl");
        return null;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    protected final boolean getListening() {
        return this.listening;
    }

    public final String O() {
        return this.paymentCard.r();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    protected final com.disney.wdpro.payments.models.c getPaymentCard() {
        return this.paymentCard;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    public final r0<Boolean> R() {
        return this.readyToAdd;
    }

    public final m0<Boolean> S() {
        return this.saveButtonEnabled;
    }

    public final String T() {
        return this.paymentCard.x();
    }

    public final r0<Boolean> U() {
        return this.shouldLockRadios;
    }

    public final String V() {
        return this.paymentCard.o();
    }

    public final r0<Throwable> W() {
        return this.tokenizeError;
    }

    public final r0<Boolean> X() {
        return this.wordFilterCheck;
    }

    public final r0<Throwable> Y() {
        return this.wordFilterError;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final boolean getIsDuplicate() {
        return this.isDuplicate;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    public final r0<Boolean> b0() {
        return this.isLoading;
    }

    public final boolean d0() {
        return this.appliedCardBalance.getValue() != null && E();
    }

    public final void e0() {
        DisplayCard displayCard;
        if (!d0() || (displayCard = (DisplayCard) this.appliedCardBalance.getValue()) == null) {
            return;
        }
        this.cardToSave.setValue(new y(displayCard));
    }

    public final void f0(DisplayCard displayCard, Boolean displaySecCode) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.isEditMode = true;
        this.securityCodeNeeded = displaySecCode != null ? displaySecCode.booleanValue() : true;
        this.appliedCardBalance.setValue(displayCard);
        this.paymentCard = displayCard.getDetails();
        E();
    }

    public final void g0(boolean z) {
        this.isDuplicate = z;
    }

    public final void h0(Activity activity) {
        this.hostedAct = activity;
    }

    public final void i0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    protected final void j0(boolean z) {
        this.listening = z;
    }

    public final void k0(boolean valid) {
        this.paymentCard.S(Boolean.valueOf(valid));
    }

    public final void l0(boolean z) {
        this.securityCodeNeeded = z;
    }

    public final void m0(boolean z) {
        this.touched = z;
    }

    public final void n0(String nickname) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.paymentCard.R(nickname);
    }

    public final void o0() {
        this._saveButtonEnabled.setValue(Boolean.valueOf(d0()));
    }

    public final void p0(String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        this.paymentCard.Z(securityCode);
        E();
    }
}
