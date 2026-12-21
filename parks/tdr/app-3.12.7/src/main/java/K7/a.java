package K7;

import A7.CreditCardForm;
import D7.GetCreditCardEmailResponse;
import F7.CardTokenForm;
import F7.CardTokenResponse;
import L7.EnumC1431b;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.PaymentService;
import jp.tokyodisneyresort.portalapp.domain.apis.VeriTransService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: CreditLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"LK7/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;", "paymentService", "Ljp/tokyodisneyresort/portalapp/domain/apis/VeriTransService;", "veriTransService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;Ljp/tokyodisneyresort/portalapp/domain/apis/VeriTransService;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "f", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "", "cardToken", "a", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "c", "Lza/G;", "b", "()V", "LF7/a;", "cardTokenForm", "LF7/b;", "d", "(LF7/a;)LF7/b;", "LL7/b;", "scene", "LD7/c;", "e", "(LL7/b;)LD7/c;", "Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;", "getPaymentService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;", "Ljp/tokyodisneyresort/portalapp/domain/apis/VeriTransService;", "getVeriTransService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/VeriTransService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final PaymentService paymentService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final VeriTransService veriTransService;

    @p139k7.a
    public a(PaymentService paymentService, VeriTransService veriTransService) {
        C4448t.f(paymentService, "paymentService");
        C4448t.f(veriTransService, "veriTransService");
        this.paymentService = paymentService;
        this.veriTransService = veriTransService;
    }

    public final CreditCardResponse a(String cardToken) throws ServerErrorException {
        C4448t.f(cardToken, "cardToken");
        CreditCardResponse creditCardResponseBody = this.paymentService.addCreditCard(new CreditCardForm(cardToken)).execute().body();
        if (creditCardResponseBody != null) {
            return creditCardResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void b() throws IOException {
        this.paymentService.deleteCreditCardInfo().execute();
    }

    public final CreditCardResponse c(String cardToken) throws ServerErrorException {
        C4448t.f(cardToken, "cardToken");
        CreditCardResponse creditCardResponseBody = this.paymentService.editCreditCardInfo(new CreditCardForm(cardToken)).execute().body();
        if (creditCardResponseBody != null) {
            return creditCardResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final CardTokenResponse d(CardTokenForm cardTokenForm) throws ServerErrorException {
        C4448t.f(cardTokenForm, "cardTokenForm");
        CardTokenResponse cardTokenResponseBody = this.veriTransService.requestCardToken(cardTokenForm).execute().body();
        if (cardTokenResponseBody != null) {
            return cardTokenResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final GetCreditCardEmailResponse e(EnumC1431b scene) throws ServerErrorException {
        C4448t.f(scene, "scene");
        GetCreditCardEmailResponse getCreditCardEmailResponseBody = this.paymentService.requestCreditCardEmail(scene).execute().body();
        if (getCreditCardEmailResponseBody != null) {
            return getCreditCardEmailResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final CreditCardResponse f() throws ServerErrorException {
        CreditCardResponse creditCardResponseBody = this.paymentService.requestCreditCardInfo().execute().body();
        if (creditCardResponseBody != null) {
            return creditCardResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }
}
