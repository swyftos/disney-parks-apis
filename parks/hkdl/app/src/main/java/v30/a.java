package v30;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.payments.models.h;
import com.disney.wdpro.payments.models.i;
import com.disney.wdpro.payments.models.j;
import com.disney.wdpro.payments.models.l;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010$\u001a\u0012\u0012\u000e\b\u0001\u0012\n #*\u0004\u0018\u00010\"0\"0!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020&¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u0004\u0018\u00010&¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u0004\u0018\u00010&¢\u0006\u0004\b0\u0010-J\u000f\u00101\u001a\u0004\u0018\u00010&¢\u0006\u0004\b1\u0010-J\u000f\u00102\u001a\u0004\u0018\u00010&¢\u0006\u0004\b2\u0010-J\u000f\u00103\u001a\u0004\u0018\u00010&¢\u0006\u0004\b3\u0010-J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0004\b6\u00107J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u000208¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u000208¢\u0006\u0004\b<\u0010:J\u0015\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u000208¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020\u00052\u0006\u0010@\u001a\u00020&¢\u0006\u0004\bA\u0010BJ'\u0010F\u001a\u00020\u00052\u0006\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020&2\b\b\u0002\u0010E\u001a\u000208¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u00052\u0006\u0010N\u001a\u00020&¢\u0006\u0004\bO\u0010BJ\u0015\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020&¢\u0006\u0004\bQ\u0010BJ\u0015\u0010R\u001a\u00020\u00052\u0006\u0010 \u001a\u000205¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u000208¢\u0006\u0004\bT\u0010:J\u000f\u0010U\u001a\u00020\u0015H\u0000¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0005¢\u0006\u0004\bW\u0010\u0007J\r\u0010X\u001a\u00020\u0005¢\u0006\u0004\bX\u0010\u0007J\u0015\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u0002082\b\u0010H\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0005H\u0000¢\u0006\u0004\b]\u0010\u0007R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\"\u0010c\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010b\u001a\u0004\bd\u0010:\"\u0004\be\u0010?R(\u0010g\u001a\b\u0012\u0004\u0012\u00020&0f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR*\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010m0f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010h\u001a\u0004\bo\u0010j\"\u0004\bp\u0010lR(\u0010r\u001a\b\u0012\u0004\u0012\u00020q0f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010h\u001a\u0004\bs\u0010j\"\u0004\bt\u0010lR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u0002080f8\u0006¢\u0006\f\n\u0004\bu\u0010h\u001a\u0004\bb\u0010jR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u0002080f8\u0006¢\u0006\f\n\u0004\bv\u0010h\u001a\u0004\bw\u0010jR\u001f\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150f8\u0006¢\u0006\f\n\u0004\bx\u0010h\u001a\u0004\by\u0010jR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010hR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00020{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR'\u0010\u0080\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010-\"\u0005\b\u0083\u0001\u0010BR\u0019\u0010\u0084\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0081\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u0087\u0001\u001a\u0006\b\u008d\u0001\u0010\u0089\u0001\"\u0006\b\u008e\u0001\u0010\u008b\u0001R*\u0010\u008f\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0087\u0001\u001a\u0006\b\u0090\u0001\u0010\u0089\u0001\"\u0006\b\u0091\u0001\u0010\u008b\u0001R*\u0010\u0092\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0087\u0001\u001a\u0006\b\u0093\u0001\u0010\u0089\u0001\"\u0006\b\u0094\u0001\u0010\u008b\u0001R&\u0010\u0095\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010b\u001a\u0005\b\u0096\u0001\u0010:\"\u0005\b\u0097\u0001\u0010?R&\u0010\u0098\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010b\u001a\u0005\b\u0099\u0001\u0010:\"\u0005\b\u009a\u0001\u0010?R&\u0010\u009b\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010b\u001a\u0005\b\u009c\u0001\u0010:\"\u0005\b\u009d\u0001\u0010?R&\u0010\u009e\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009e\u0001\u0010b\u001a\u0005\b\u009e\u0001\u0010:\"\u0005\b\u009f\u0001\u0010?R\u0018\u0010 \u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010bR\u0018\u0010¡\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010bR,\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u0002080f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010h\u001a\u0005\b£\u0001\u0010j\"\u0005\b¤\u0001\u0010lR\u0019\u0010¥\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001¨\u0006ª\u0001"}, d2 = {"Lv30/a;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/payments/models/a;", "H", "()Lcom/disney/wdpro/payments/models/a;", "", "E", "()V", "onCleared", "u0", "w0", "Lq30/i;", "event", "onCardTokenized", "(Lq30/i;)V", "Lcom/disney/wdpro/payments/models/h;", "guest", "Lcom/disney/wdpro/payments/models/e;", "content", "r0", "(Lcom/disney/wdpro/payments/models/h;Lcom/disney/wdpro/payments/models/e;)V", "Lr30/b;", "displayCard", "s0", "(Lcom/disney/wdpro/payments/models/h;Lcom/disney/wdpro/payments/models/e;Lr30/b;)V", "Lcom/disney/wdpro/payments/models/c;", "U", "()Lcom/disney/wdpro/payments/models/c;", "cardDetails", "H0", "(Lcom/disney/wdpro/payments/models/c;)V", "Lf30/c;", "country", "", "Lf30/d;", "kotlin.jvm.PlatformType", "g0", "(Lf30/c;)[Lf30/d;", "", "cardNumber", "Lg30/a;", "cardType", "i0", "(Ljava/lang/String;Lg30/a;)V", "V", "()Ljava/lang/String;", "J", "K", "a0", "S", "X", "M", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "N", "()Ljava/util/List;", "", "o0", "()Z", "l0", "n0", "save", "I", "(Z)V", "securityCode", "J0", "(Ljava/lang/String;)V", "month", "year", "fourDigitYear", "G0", "(Ljava/lang/String;Ljava/lang/String;Z)V", "address", "C0", "(Lcom/disney/wdpro/payments/models/a;)V", "originalAddress", "D0", "(Lcom/disney/wdpro/payments/models/a;Lcom/disney/wdpro/payments/models/a;)V", "name", "E0", "phoneNumber", "I0", "F0", "(Lcom/disney/wdpro/support/international_phone_numbers/e;)V", "F", "t0", "()Lr30/b;", "x0", "v0", "O", "()[Lf30/c;", "q0", "(Lcom/disney/wdpro/payments/models/a;)Z", "G", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "listening", "Z", "isUserLoggedIn", "p0", "setUserLoggedIn", "Landroidx/lifecycle/r0;", "encryptedCardNumber", "Landroidx/lifecycle/r0;", "R", "()Landroidx/lifecycle/r0;", "setEncryptedCardNumber", "(Landroidx/lifecycle/r0;)V", "Lg30/b;", "issuer", "T", "setIssuer", "", "tokenizeError", "h0", "setTokenizeError", "readyToAdd", "validAddress", "k0", "cardToSave", "L", "_selectedBillingAddress", "Landroidx/lifecycle/m0;", "selectedBillingAddress", "Landroidx/lifecycle/m0;", "c0", "()Landroidx/lifecycle/m0;", "phoneCountry", "Ljava/lang/String;", "W", "setPhoneCountry", "errorCodeFromBackend", "Lcom/disney/wdpro/support/input/validation/e;", "creditCardValidator", "Lcom/disney/wdpro/support/input/validation/e;", "P", "()Lcom/disney/wdpro/support/input/validation/e;", "setCreditCardValidator", "(Lcom/disney/wdpro/support/input/validation/e;)V", "securityCodeValidator", "b0", "setSecurityCodeValidator", "postalCodeValidator", "Y", "setPostalCodeValidator", "stateValidator", "f0", "setStateValidator", "editMode", "Q", "z0", "showSaveCardOption", "d0", "A0", "showSecurityCode", "e0", "B0", "isDuplicate", "y0", "cardOnFile", "replacingCardOnFile", "isDisneyVisa", "m0", "setDisneyVisa", "paymentCard", "Lcom/disney/wdpro/payments/models/c;", "Lf30/a;", "addrData", "Lf30/a;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCreditCardEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1#2:408\n434#3:409\n507#3,5:410\n434#3:422\n507#3,5:423\n37#4,2:415\n18#4:417\n37#4,2:428\n1563#5:418\n1634#5,3:419\n*S KotlinDebug\n*F\n+ 1 CreditCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel\n*L\n122#1:409\n122#1:410,5\n321#1:422\n321#1:423,5\n214#1:415,2\n214#1:417\n372#1:428,2\n252#1:418\n252#1:419,3\n*E\n"})
public final class a extends r1 {
    private final r0<com.disney.wdpro.payments.models.a> _selectedBillingAddress;
    private f30.a addrData;
    private final StickyEventBus bus;
    private boolean cardOnFile;
    private final r0<DisplayCard> cardToSave;
    private com.disney.wdpro.support.input.validation.e creditCardValidator;
    private boolean editMode;
    private r0<String> encryptedCardNumber;
    private String errorCodeFromBackend;
    private r0<Boolean> isDisneyVisa;
    private boolean isDuplicate;
    private boolean isUserLoggedIn;
    private r0<g30.b> issuer;
    private boolean listening;
    private com.disney.wdpro.payments.models.c paymentCard;
    private String phoneCountry;
    private com.disney.wdpro.support.input.validation.e postalCodeValidator;
    private final r0<Boolean> readyToAdd;
    private boolean replacingCardOnFile;
    private com.disney.wdpro.support.input.validation.e securityCodeValidator;
    private final m0<com.disney.wdpro.payments.models.a> selectedBillingAddress;
    private boolean showSaveCardOption;
    private boolean showSecurityCode;
    private com.disney.wdpro.support.input.validation.e stateValidator;
    private r0<Throwable> tokenizeError;
    private final r0<Boolean> validAddress;

    private final void E() {
        r0<Boolean> r0Var = this.validAddress;
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        r0Var.setValue(Boolean.valueOf(q0(cVar.l())));
    }

    private final com.disney.wdpro.payments.models.a H() {
        return new com.disney.wdpro.payments.models.a("", "", "", "", "", "");
    }

    public static /* synthetic */ void j0(a aVar, String str, g30.a aVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar2 = g30.a.CREDIT_CARD;
        }
        aVar.i0(str, aVar2);
    }

    public final void A0(boolean z) {
        this.showSaveCardOption = z;
    }

    public final void B0(boolean z) {
        this.showSecurityCode = z;
    }

    public final void C0(com.disney.wdpro.payments.models.a address) {
        Intrinsics.checkNotNullParameter(address, "address");
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        cVar.H(address);
        this._selectedBillingAddress.setValue(address);
        E();
        G();
    }

    public final void D0(com.disney.wdpro.payments.models.a address, com.disney.wdpro.payments.models.a originalAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (originalAddress != null) {
            com.disney.wdpro.payments.models.c cVar = this.paymentCard;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar = null;
            }
            if (!Intrinsics.areEqual(cVar.l(), originalAddress) && this.isUserLoggedIn) {
                return;
            }
        }
        C0(address);
    }

    public final void E0(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        cVar.M(name);
        G();
    }

    public final boolean F() {
        if (this.paymentCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        }
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        com.disney.wdpro.payments.models.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        if (cVar.q() == null) {
            return false;
        }
        com.disney.wdpro.payments.models.c cVar3 = this.paymentCard;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar3 = null;
        }
        int length = cVar3.q().length();
        t30.e eVar = t30.e.INSTANCE;
        if (length != eVar.O() + 2) {
            return false;
        }
        com.disney.wdpro.payments.models.c cVar4 = this.paymentCard;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar4 = null;
        }
        int length2 = cVar4.q().length();
        if (length2 == 4) {
            com.disney.wdpro.payments.models.c cVar5 = this.paymentCard;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar5 = null;
            }
            String strQ = cVar5.q();
            Intrinsics.checkNotNullExpressionValue(strQ, "getExprDate(...)");
            String strTake = StringsKt.take(strQ, 2);
            com.disney.wdpro.payments.models.c cVar6 = this.paymentCard;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            } else {
                cVar2 = cVar6;
            }
            String strQ2 = cVar2.q();
            Intrinsics.checkNotNullExpressionValue(strQ2, "getExprDate(...)");
            return eVar.x0(strTake, StringsKt.takeLast(strQ2, 2));
        }
        if (length2 != 6) {
            return false;
        }
        com.disney.wdpro.payments.models.c cVar7 = this.paymentCard;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar7 = null;
        }
        String strQ3 = cVar7.q();
        Intrinsics.checkNotNullExpressionValue(strQ3, "getExprDate(...)");
        String strTake2 = StringsKt.take(strQ3, 2);
        com.disney.wdpro.payments.models.c cVar8 = this.paymentCard;
        if (cVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        } else {
            cVar2 = cVar8;
        }
        String strQ4 = cVar2.q();
        Intrinsics.checkNotNullExpressionValue(strQ4, "getExprDate(...)");
        return eVar.x0(strTake2, StringsKt.takeLast(strQ4, 4));
    }

    public final void F0(com.disney.wdpro.support.international_phone_numbers.e country) {
        Intrinsics.checkNotNullParameter(country, "country");
        String strA = country.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getCode(...)");
        this.phoneCountry = strA;
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        com.disney.wdpro.payments.models.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        if (cVar.u() == null) {
            com.disney.wdpro.payments.models.c cVar3 = this.paymentCard;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar3 = null;
            }
            cVar3.W(new l("", ""));
        }
        com.disney.wdpro.payments.models.c cVar4 = this.paymentCard;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        } else {
            cVar2 = cVar4;
        }
        cVar2.u().c(country.b());
        G();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    public final void G() {
        boolean zF0;
        boolean z;
        if (this.showSecurityCode) {
            t30.e eVar = t30.e.INSTANCE;
            com.disney.wdpro.payments.models.c cVar = this.paymentCard;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar = null;
            }
            zF0 = eVar.F0(cVar.x(), (g30.b) this.issuer.getValue());
        } else {
            zF0 = true;
        }
        boolean zA0 = Intrinsics.areEqual(this.isDisneyVisa.getValue(), Boolean.TRUE) ? t30.e.INSTANCE.A0("dvis") : t30.e.INSTANCE.z0((g30.b) this.issuer.getValue());
        r0<Boolean> r0Var = this.readyToAdd;
        com.disney.wdpro.payments.models.c cVar2 = this.paymentCard;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar2 = null;
        }
        String strO = cVar2.o();
        if (strO != null && !StringsKt.isBlank(strO) && zA0) {
            t30.e eVar2 = t30.e.INSTANCE;
            com.disney.wdpro.payments.models.c cVar3 = this.paymentCard;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar3 = null;
            }
            if (eVar2.q0(cVar3.p())) {
                com.disney.wdpro.payments.models.c cVar4 = this.paymentCard;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar4 = null;
                }
                if (eVar2.o0(cVar4.l())) {
                    com.disney.wdpro.payments.models.c cVar5 = this.paymentCard;
                    if (cVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                        cVar5 = null;
                    }
                    if (eVar2.B0(cVar5.q()) && zF0) {
                        com.disney.wdpro.payments.models.c cVar6 = this.paymentCard;
                        if (cVar6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                            cVar6 = null;
                        }
                        l lVarU = cVar6.u();
                        z = eVar2.D0(lVarU != null ? lVarU.b() : null, Intrinsics.areEqual(this.phoneCountry, Locale.US.getCountry()) || Intrinsics.areEqual(this.phoneCountry, Locale.CANADA.getCountry())) && F() && !this.isDuplicate;
                    }
                }
            }
        }
        r0Var.setValue(Boolean.valueOf(z));
    }

    public final void G0(String month, String year, boolean fourDigitYear) {
        String str;
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(year, "year");
        if (fourDigitYear) {
            str = month + year;
        } else {
            str = StringsKt.padStart(month, 2, '0') + year;
        }
        if (str != null) {
            com.disney.wdpro.payments.models.c cVar = this.paymentCard;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar = null;
            }
            cVar.P(str);
        }
        G();
    }

    public final void H0(com.disney.wdpro.payments.models.c cardDetails) {
        Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
        com.disney.wdpro.payments.models.a aVarL = cardDetails.l();
        com.disney.wdpro.payments.models.a aVar = aVarL != null ? new com.disney.wdpro.payments.models.a(aVarL.e(), aVarL.f(), aVarL.a(), aVarL.b(), aVarL.d(), aVarL.c()) : H();
        com.disney.wdpro.payments.models.c cVarA = new com.disney.wdpro.payments.models.c.a().q(cardDetails.f()).l(cardDetails.B()).g(cardDetails.o()).u(cardDetails.y()).s(cardDetails.x()).v(cardDetails.e()).i(cardDetails.q()).h(cardDetails.p()).d(aVar).b(cardDetails.b()).n(cardDetails.t() != null ? new i(cardDetails.t().a(), cardDetails.t().c(), cardDetails.t().b()) : null).o(cardDetails.u() != null ? new l(cardDetails.u().a(), cardDetails.u().b()) : null).m(cardDetails.s()).r(cardDetails.w() != null ? new j(cardDetails.w().a(), cardDetails.w().b()) : null).v(cardDetails.e()).w(cardDetails.D()).x(cardDetails.E()).c(cardDetails.z()).j(cardDetails.A()).t(cardDetails.C()).f(cardDetails.n()).e(cardDetails.m()).k(cardDetails.d()).p(cardDetails.v()).a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        this.paymentCard = cVarA;
        this._selectedBillingAddress.setValue(aVar);
    }

    public final void I(boolean save) {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        cVar.j(save);
    }

    public final void I0(String phoneNumber) throws IOException {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        com.disney.wdpro.payments.models.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        if (cVar.u() == null) {
            com.disney.wdpro.payments.models.c cVar3 = this.paymentCard;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar3 = null;
            }
            cVar3.W(new l("", ""));
        }
        com.disney.wdpro.payments.models.c cVar4 = this.paymentCard;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        } else {
            cVar2 = cVar4;
        }
        l lVarU = cVar2.u();
        StringBuilder sb = new StringBuilder();
        int length = phoneNumber.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = phoneNumber.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        lVarU.d(sb.toString());
        G();
    }

    public final com.disney.wdpro.payments.models.a J() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        return cVar.l();
    }

    public final void J0(String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        cVar.Z(securityCode);
        G();
    }

    public final String K() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        return cVar.p();
    }

    public final r0<DisplayCard> L() {
        return this.cardToSave;
    }

    public final String M() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        l lVarU = cVar.u();
        if (lVarU != null) {
            return lVarU.a();
        }
        return null;
    }

    public final List<com.disney.wdpro.support.international_phone_numbers.e> N() {
        return CollectionsKt.emptyList();
    }

    public final f30.c[] O() {
        return null;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getCreditCardValidator() {
        return this.creditCardValidator;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final boolean getEditMode() {
        return this.editMode;
    }

    public final r0<String> R() {
        return this.encryptedCardNumber;
    }

    public final String S() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        return cVar.q();
    }

    public final r0<g30.b> T() {
        return this.issuer;
    }

    public final com.disney.wdpro.payments.models.c U() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
        return null;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final String getErrorCodeFromBackend() {
        return this.errorCodeFromBackend;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final String getPhoneCountry() {
        return this.phoneCountry;
    }

    public final String X() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        l lVarU = cVar.u();
        if (lVarU != null) {
            return lVarU.b();
        }
        return null;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getPostalCodeValidator() {
        return this.postalCodeValidator;
    }

    public final r0<Boolean> Z() {
        return this.readyToAdd;
    }

    public final String a0() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        return cVar.x();
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    public final m0<com.disney.wdpro.payments.models.a> c0() {
        return this.selectedBillingAddress;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final boolean getShowSaveCardOption() {
        return this.showSaveCardOption;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final boolean getShowSecurityCode() {
        return this.showSecurityCode;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getStateValidator() {
        return this.stateValidator;
    }

    public final f30.d[] g0(f30.c country) {
        Intrinsics.checkNotNullParameter(country, "country");
        return new f30.d[0];
    }

    public final r0<Throwable> h0() {
        return this.tokenizeError;
    }

    public final void i0(String cardNumber, g30.a cardType) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (t30.e.INSTANCE.v0(cardNumber)) {
            throw null;
        }
    }

    public final r0<Boolean> k0() {
        return this.validAddress;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final boolean getCardOnFile() {
        return this.cardOnFile;
    }

    public final r0<Boolean> m0() {
        return this.isDisneyVisa;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final boolean getReplacingCardOnFile() {
        return this.replacingCardOnFile;
    }

    public final boolean o0() {
        com.disney.wdpro.payments.models.c cVar = this.paymentCard;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        }
        return cVar.f();
    }

    @Subscribe
    public final void onCardTokenized(q30.i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    protected void onCleared() {
        super.onCleared();
        u0();
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final boolean getIsUserLoggedIn() {
        return this.isUserLoggedIn;
    }

    public final boolean q0(com.disney.wdpro.payments.models.a address) {
        return t30.e.INSTANCE.o0(address);
    }

    public final void r0(h guest, com.disney.wdpro.payments.models.e content) throws IOException {
        Intrinsics.checkNotNullParameter(guest, "guest");
        this.addrData = content != null ? content.a() : null;
        com.disney.wdpro.payments.models.c.a aVar = new com.disney.wdpro.payments.models.c.a();
        if (guest.d() != null && guest.e() != null) {
            String strD = guest.d();
            String strF = guest.f();
            aVar.h(strD + " " + ((strF == null || strF.length() == 0) ? "" : guest.f() + " ") + guest.e());
        }
        com.disney.wdpro.payments.models.a aVarA = guest.a();
        if (aVarA != null) {
            aVar.d(aVarA);
            this._selectedBillingAddress.setValue(aVarA);
        }
        String strG = guest.g();
        boolean z = false;
        if (strG != null) {
            String strC = guest.c();
            StringBuilder sb = new StringBuilder();
            int length = strG.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = strG.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            aVar.o(new l(strC, sb.toString()));
            if (content != null) {
                content.a();
            }
            this.phoneCountry = "US";
        }
        String strH = guest.h();
        if (strH != null && strH.length() > 0) {
            z = true;
        }
        this.isUserLoggedIn = z;
        com.disney.wdpro.payments.models.c cVarA = aVar.a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        H0(cVarA);
        List<com.disney.wdpro.payments.models.d> listB = guest.b();
        Intrinsics.checkNotNullExpressionValue(listB, "getCardsOnFile(...)");
        if (listB.isEmpty()) {
            return;
        }
        this.replacingCardOnFile = true;
    }

    public final void s0(h guest, com.disney.wdpro.payments.models.e content, DisplayCard displayCard) throws IOException {
        Intrinsics.checkNotNullParameter(guest, "guest");
        r0(guest, content);
        if (displayCard != null) {
            com.disney.wdpro.payments.models.c cVar = null;
            if (displayCard.getDetails().u() == null) {
                com.disney.wdpro.payments.models.c details = displayCard.getDetails();
                com.disney.wdpro.payments.models.c cVar2 = this.paymentCard;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar2 = null;
                }
                details.W(cVar2.u());
            } else {
                this.phoneCountry = displayCard.getPhoneCountry();
            }
            if (!displayCard.getDetails().B() || this.editMode) {
                displayCard.getDetails().J(displayCard.getDisplayNumber());
                displayCard.getDetails().i(displayCard.getIssuer());
                H0(displayCard.getDetails());
                boolean isCardOnFile = displayCard.getIsCardOnFile();
                this.cardOnFile = isCardOnFile;
                this.replacingCardOnFile = !isCardOnFile && this.replacingCardOnFile;
                this.encryptedCardNumber.setValue(displayCard.getDisplayNumber());
                this.isDisneyVisa.setValue(Boolean.valueOf(displayCard.getIsDisneyVisa()));
                this.issuer.setValue(displayCard.getIssuer());
                com.disney.wdpro.payments.models.c cVar3 = this.paymentCard;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                } else {
                    cVar = cVar3;
                }
                cVar.Z("");
                return;
            }
            com.disney.wdpro.payments.models.c cVar4 = this.paymentCard;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar4 = null;
            }
            cVar4.T(true);
            String strP = displayCard.getDetails().p();
            if (strP != null) {
                com.disney.wdpro.payments.models.c cVar5 = this.paymentCard;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar5 = null;
                }
                cVar5.M(strP);
            }
            String strQ = displayCard.getDetails().q();
            if (strQ != null) {
                com.disney.wdpro.payments.models.c cVar6 = this.paymentCard;
                if (cVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar6 = null;
                }
                cVar6.P(strQ);
            }
            String strX = displayCard.getDetails().x();
            if (strX != null) {
                com.disney.wdpro.payments.models.c cVar7 = this.paymentCard;
                if (cVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar7 = null;
                }
                cVar7.Z(strX);
            }
            j0(this, displayCard.getDisplayNumber(), null, 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public final DisplayCard t0() {
        com.disney.wdpro.payments.models.c cVar;
        com.disney.wdpro.payments.models.c cVar2;
        com.disney.wdpro.payments.models.c cVar3 = this.paymentCard;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar3 = null;
        }
        if (cVar3.l().b() != null) {
            com.disney.wdpro.payments.models.c cVar4 = this.paymentCard;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar4 = null;
            }
            String strB = cVar4.l().b();
            Intrinsics.checkNotNullExpressionValue(strB, "getAddressLine2(...)");
            if (StringsKt.isBlank(strB)) {
                cVar2 = this.paymentCard;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar2 = null;
                }
                cVar2.l().h(null);
            } else {
                com.disney.wdpro.payments.models.c cVar5 = this.paymentCard;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                    cVar5 = null;
                }
                String strB2 = cVar5.l().b();
                Intrinsics.checkNotNullExpressionValue(strB2, "getAddressLine2(...)");
                if (strB2.length() == 0) {
                    cVar2 = this.paymentCard;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                        cVar2 = null;
                    }
                    cVar2.l().h(null);
                }
            }
        }
        String str = (String) this.encryptedCardNumber.getValue();
        if (str != null) {
            com.disney.wdpro.payments.models.c cVar6 = this.paymentCard;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
                cVar6 = null;
            }
            cVar6.J(str);
        }
        String str2 = (String) this.encryptedCardNumber.getValue();
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        g30.b bVar = (g30.b) this.issuer.getValue();
        com.disney.wdpro.payments.models.c cVar7 = this.paymentCard;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentCard");
            cVar = null;
        } else {
            cVar = cVar7;
        }
        Boolean bool = (Boolean) this.isDisneyVisa.getValue();
        return new DisplayCard(str3, bVar, cVar, bool != null ? bool.booleanValue() : false, this.cardOnFile, false, this.phoneCountry, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 0.0d, false, false, false, false, 2097056, null);
    }

    public final void u0() {
        if (this.listening) {
            this.listening = false;
            this.bus.unregister(this);
        }
    }

    public final void v0() {
        this.editMode = false;
        this.encryptedCardNumber.setValue((Object) null);
        this.issuer.setValue((Object) null);
        this.cardToSave.setValue((Object) null);
        this.cardOnFile = false;
    }

    public final void w0() {
        if (this.listening) {
            return;
        }
        this.bus.register(this);
        this.listening = true;
    }

    public final void x0() {
        this.cardToSave.setValue(t0());
    }

    public final void y0(boolean z) {
        this.isDuplicate = z;
    }

    public final void z0(boolean z) {
        this.editMode = z;
    }
}
